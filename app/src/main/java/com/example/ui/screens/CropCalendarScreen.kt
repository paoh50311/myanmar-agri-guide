package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.AppLanguage
import com.example.data.AppStrings
import com.example.viewmodel.AgriViewModel

data class SeasonCalendar(
    val seasonName: String,
    val months: String,
    val recommendedCrops: List<String>,
    val description: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CropCalendarScreen(
    viewModel: AgriViewModel,
    currentLang: AppLanguage,
    onBack: () -> Unit
) {
    val seasons = listOf(
        SeasonCalendar(
            seasonName = "မိုးဦးရာသီ (Early Monsoon)",
            months = "မေလ မှ ဇူလိုင်လ",
            recommendedCrops = listOf("ဆန်စပါး (မိုးစပါး)", "ပြောင်း (မိုးဦး)", "နှမ်း (မိုးဦး)", "မြေပဲ (မိုးဦး)", "ငရုတ် (မိုးစိုက်)", "သရက်ပင်စိုက်ပျိုးခြင်း"),
            description = "မိုးရေချိန်စတင်ရရှိချိန်ဖြစ်ပြီး မြေပြုပြင်ခြင်းနှင့် မျိုးစေ့ချခြင်းအတွက် အကောင်းဆုံးကာလဖြစ်သည်။ စပါး၊ ပြောင်း၊ နှမ်းနှင့် မြေပဲများကို ဤကာလတွင် စတင်စိုက်ပျိုးကြသည်။"
        ),
        SeasonCalendar(
            seasonName = "မိုးနှောင်းရာသီ (Late Monsoon)",
            months = "သြဂုတ်လ မှ အောက်တိုဘာလ",
            recommendedCrops = listOf("ပဲတီစိမ်း", "မတ်ပဲ", "နေကြာ", "မြေပဲ (ဆောင်းဦး)", "ပြောင်း (မိုးနှောင်း)"),
            description = "မိုးရေချိန် လျော့နည်းလာပြီး သီးနှံများ ရင့်မှည့်ချိန်နှင့် ပဲမျိုးစုံ၊ ဆီထွက်သီးနှံများကို ဆောင်းသီးနှံအဖြစ် ကူးပြောင်းစိုက်ပျိုးသည့် ကာလဖြစ်သည်။"
        ),
        SeasonCalendar(
            seasonName = "ဆောင်းရာသီ (Winter Season)",
            months = "နိုဝင်ဘာလ မှ ဖေဖော်ဝါရီလ",
            recommendedCrops = listOf("ခရမ်းချဉ်", "ငရုတ်", "ကြက်သွန်ဖြူ/နီ", "ဂေါ်ဖီ၊ ပန်းဂေါ်ဖီ", "ဆောင်းစပါး/နွေစပါး ပျိုးထောင်"),
            description = "အေးမြပြီး ခြောက်သွေ့သော ရာသီဥတုဖြစ်ကာ ဟင်းသီးဟင်းရွက်နှင့် ဥစားသီးနှံများ အထူးဖြစ်ထွန်းသည်။ မှိုရောဂါနှင့် နှင်းဒဏ်ကို ဂရုစိုက်ရသည်။"
        ),
        SeasonCalendar(
            seasonName = "နွေရာသီ (Summer Season)",
            months = "မတ်လ မှ ဧပြီလ",
            recommendedCrops = listOf("နွေစပါး", "ေရသွင်း ဟင်းသီးဟင်းရွက်များ (သခွား၊ ဖရဲ၊ ငရုတ်)", "မုံလာဥ"),
            description = "အပူချိန်မြင့်မားပြီး ရေလိုအပ်ချက် အများဆုံးဖြစ်သော ကာလဖြစ်သည်။ ရေသွင်းစနစ် (Drip Irrigation) ကို အထူးအသုံးပြုသင့်သည်။"
        )
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = if (currentLang == AppLanguage.PAO) "စိုက်ပျိုးချိန် ပြက္ခဒိန် (Crop Calendar)" else "📅 စိုက်ပျိုးချိန် ပြက္ခဒိန် (Crop Calendar)", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.surface)
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(MaterialTheme.colorScheme.surfaceContainerLow)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.DateRange, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(36.dp))
                        Spacer(modifier = Modifier.width(16.dp))
                        Column {
                            Text(text = "ရာသီဥတုအလိုက် စိုက်ပျိုးချိန်ပြက္ခဒိန်", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = MaterialTheme.colorScheme.onPrimaryContainer)
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(text = "ဒေသအလိုက်နှင့် ရာသီအလိုက် သင့်လျော်သော သီးနှံများကို အလွယ်တကူ ကြည့်ရှုပါ။", fontSize = 12.sp, color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f))
                        }
                    }
                }
            }

            items(seasons) { season ->
                SeasonCard(season = season)
            }
        }
    }
}

@Composable
fun SeasonCard(season: SeasonCalendar) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Text(text = season.seasonName, fontWeight = FontWeight.Bold, fontSize = 17.sp, color = MaterialTheme.colorScheme.primary)
                Badge { Text(text = season.months, fontSize = 11.sp) }
            }
            Text(text = season.description, fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Divider()
            Text(text = "🌱 ဤရာသီတွင် စိုက်ပျိုးသင့်သော သီးနှံများ -", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurface)
            season.recommendedCrops.forEach { crop ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.CheckCircle, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = crop, fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurface, fontWeight = FontWeight.Medium)
                }
            }
        }
    }
}
