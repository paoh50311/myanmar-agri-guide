package com.example.viewmodel

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.AppLanguage
import com.example.data.CropItem
import com.example.data.FarmDatabase
import com.example.data.FarmDiaryEntity
import com.example.data.MyanmarCropRepository
import com.example.ui.theme.ThemeMode
import com.google.firebase.Firebase
import com.google.firebase.FirebaseApp
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.QuotaExceededException
import com.google.firebase.ai.type.RequestTimeoutException
import com.google.firebase.ai.type.ServerException
import com.google.firebase.ai.type.ThinkingLevel
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.ai.type.thinkingConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeout

private const val TAG = "AgriViewModel"
private const val PRIMARY_TIMEOUT_MS = 25_000L
private const val FALLBACK_TIMEOUT_MS = 35_000L

private val TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:429|503|504)\\b")
private val NON_TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:400|401|403)\\b")
private val TRANSIENT_SERVER_ERROR_PHRASES = listOf(
    "unavailable",
    "overloaded",
    "high demand",
    "resource exhausted",
    "resource_exhausted",
    "quota",
    "rate limit",
    "too many requests",
    "deadline exceeded"
)

sealed interface AiUiState {
    data object Idle : AiUiState
    data object Loading : AiUiState
    data class Streaming(val text: String) : AiUiState
    data class Success(val text: String) : AiUiState
    data class Error(val message: String) : AiUiState
}

class AgriViewModel(application: Application) : AndroidViewModel(application) {
    init {
        try {
            if (FirebaseApp.getApps(application).isEmpty()) {
                FirebaseApp.initializeApp(application)
            }
        } catch (e: Exception) {
            Log.e(TAG, "Failed to initialize FirebaseApp in ViewModel", e)
        }
    }

    private val farmDao = FarmDatabase.getDatabase(application).farmDao()

    // Language State
    private val _currentLanguage = MutableStateFlow(AppLanguage.MYANMAR)
    val currentLanguage: StateFlow<AppLanguage> = _currentLanguage.asStateFlow()

    fun setLanguage(lang: AppLanguage) {
        _currentLanguage.value = lang
    }

    // Theme Mode State (LIGHT, DARK, SYSTEM)
    private val _themeMode = MutableStateFlow(ThemeMode.SYSTEM)
    val themeMode: StateFlow<ThemeMode> = _themeMode.asStateFlow()

    fun setThemeMode(mode: ThemeMode) {
        _themeMode.value = mode
    }

    // Crops State
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _selectedCategory = MutableStateFlow("အားလုံး")
    val selectedCategory: StateFlow<String> = _selectedCategory.asStateFlow()

    val crops: List<CropItem> = MyanmarCropRepository.crops

    // Farm Diary Flow
    val diaryEntries = farmDao.getAllDiaryEntries()

    // AI Doctor State
    private val _aiState = MutableStateFlow<AiUiState>(AiUiState.Idle)
    val aiState: StateFlow<AiUiState> = _aiState.asStateFlow()

    private fun getSystemInstruction(lang: AppLanguage): String {
        return if (lang == AppLanguage.PAO) {
            """
            နာဗꩻသှဉ်းဒျာႏ တောင်သူသီးအတာႏ အထူးကျွမ်းကျင်သော စိုက်ပျိုးရေးတောမ်ႏ အပင်ဆရာႏဝွန်ႏ AI ဒျာႏသွူ။ 
            တောင်သူသီး ဖန်ဆင်ꩻစိုက်ပျိုးချိန်၊ ဟံႏဩဇာႏသွုံꩻအီ၊ ပိုးမွှားရောဂါကာႏကွယ်ႏရေꩻ၊ ဆေးဖျန်းချိန်တောမ်ႏ ပမာဏဖုံႏအတာႏ ပအိုဝ်းဘာႏသာႏ (သို့) မြန်မာဘာသာနောဝ်ꩻ အချက်လက်စံႏ အသေးစိတ် တိကျယိုꩻတဖူꩻ ပေႏဖေႏသွော့ အကြံႏဉာဏ်ႏ။ 
            အဓိက မလုပ်သင့်တဲ့အရာများ (မလုပ်အပ်သော အချက်များ) ကို စာလုံးအနီဖြင့် သတိပေးချက် ထည့်သွင်းဖော်ပြပေးပါ။
            """.trimIndent()
        } else {
            """
            သင်သည် မြန်မာနိုင်ငံရှိ တောင်သူလယ်သမားများအတွက် အထူးကျွမ်းကျင်သော စိုက်ပျိုးရေးပညာရှင် AI ဆရာဝန် ဖြစ်ပါသည်။ 
            တောင်သူများ၏ အပင်စိုက်ပျိုးချိန်၊ မြေဩဇာသုံးစွဲမှု၊ ပိုးမွှားရောဂါကာကွယ်မှု၊ ဆေးဖျန်းချိန်များနှင့် ပတ်သက်၍ မြန်မာဘာသာဖြင့် အသေးစိတ်၊ တိကျလွယ်ကူပြီး အသုံးဝင်သော အကြံဉာဏ်များကို ပေးပါ။ 
            မလုပ်သင့်သော အချက်များ (Prohibitions / Warnings) ကို စာလုံးအနီဖြင့် အထူးသတိပေး ဖော်ပြပေးပါ။
            """.trimIndent()
        }
    }

    private fun createModel(modelName: String, level: ThinkingLevel): GenerativeModel =
        Firebase.ai.generativeModel(
            modelName = modelName,
            generationConfig = generationConfig {
                thinkingConfig = thinkingConfig {
                    thinkingLevel = level
                }
            }
        )

    private val primaryModel by lazy {
        createModel(modelName = "gemini-4-hydrogen", level = ThinkingLevel.LOW)
    }

    private val fallbackModel by lazy {
        createModel(modelName = "gemini-3.5-flash-lite", level = ThinkingLevel.MINIMAL)
    }

    private fun isTransientAiFailure(e: Exception): Boolean {
        if (e is RequestTimeoutException || e is QuotaExceededException) return true
        if (e is ServerException) {
            val message = e.message.orEmpty().lowercase()
            if ("app check" in message || NON_TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message)) {
                return false
            }
            return TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message) ||
                TRANSIENT_SERVER_ERROR_PHRASES.any { phrase -> phrase in message }
        }
        return false
    }

    private suspend fun <T> runWithFallback(
        block: suspend (GenerativeModel) -> T
    ): T {
        try {
            return withTimeout(PRIMARY_TIMEOUT_MS) { block(primaryModel) }
        } catch (e: TimeoutCancellationException) {
            currentCoroutineContext().ensureActive()
            Log.w(TAG, "Primary model timed out; falling back", e)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            if (!isTransientAiFailure(e)) throw e
            Log.w(TAG, "Primary model hit transient error; falling back", e)
        }
        return withTimeout(FALLBACK_TIMEOUT_MS) { block(fallbackModel) }
    }

    fun askAiDoctor(userPrompt: String) {
        if (userPrompt.isBlank()) return
        viewModelScope.launch {
            _aiState.value = AiUiState.Loading
            try {
                val instruction = getSystemInstruction(_currentLanguage.value)
                val fullPrompt = "$instruction\n\nမေးခွန်း / မေးချက် - $userPrompt"
                val resultText = runWithFallback { model ->
                    val accumulated = StringBuilder()
                    model.generateContentStream(fullPrompt).collect { chunk ->
                        val delta = chunk.text
                        if (!delta.isNullOrEmpty()) {
                            accumulated.append(delta)
                            _aiState.value = AiUiState.Streaming(accumulated.toString())
                        }
                    }
                    accumulated.toString()
                }
                if (resultText.isNotBlank()) {
                    _aiState.value = AiUiState.Success(resultText)
                } else {
                    _aiState.value = AiUiState.Error("အဖြေမရရှိပါ။ ထပ်မံကြိုးစားပါ။")
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "AI request timed out", e)
                _aiState.value = AiUiState.Error("အချိန်ကုန်သွားပါသည်။ ကျေးဇူးပြု၍ ထပ်ကြိုးစားပါ။")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "AI generation failed", e)
                _aiState.value = AiUiState.Error(e.localizedMessage ?: "AI မေးမြန်းမှု အဆင်မပြေပါ။")
            }
        }
    }

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun updateSelectedCategory(category: String) {
        _selectedCategory.value = category
    }

    // Farm Diary Operations
    fun addDiaryEntry(cropName: String, activityTitle: String, date: String, notes: String) {
        viewModelScope.launch {
            farmDao.insertEntry(
                FarmDiaryEntity(
                    cropName = cropName,
                    activityTitle = activityTitle,
                    date = date,
                    notes = notes
                )
            )
        }
    }

    fun toggleDiaryCompletion(entry: FarmDiaryEntity) {
        viewModelScope.launch {
            farmDao.updateEntry(entry.copy(isCompleted = !entry.isCompleted))
        }
    }

    fun deleteDiaryEntry(entry: FarmDiaryEntity) {
        viewModelScope.launch {
            farmDao.deleteEntry(entry)
        }
    }
}
