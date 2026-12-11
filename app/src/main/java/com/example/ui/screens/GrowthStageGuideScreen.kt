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

data class GrowthStageInfo(
    val stageTitle: String,
    val timeDuration: String,
    val fertilizerRecommendation: String,
    val pesticideRecommendation: String,
    val dosageAndRatio: String,
    val importantNotes: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GrowthStageGuideScreen(
    viewModel: AgriViewModel,
    currentLang: AppLanguage,
    onBack: () -> Unit
) {
    val stages = listOf(
        GrowthStageInfo(
            stageTitle = "အဆင့် ၁ - မြေပြင်ချိန်နှင့် အခြေခံမြေဩဇာထည့်သွင်းခြင်း",
            timeDuration = "စိုက်ပျိုးရန် (၁) ပတ်အလို မှ နေ့စိုက်ချိန်",
            fertilizerRecommendation = "နွားချေးဆွေး (သို့) မြေဆွေး (၁-၂ လှည်း) + တီစူပါ (TSP) ၅၀ ကီလိုဂရမ်",
            pesticideRecommendation = "မြေကြီးတွင်းရှိ ပိုးလောက်ကောင်နှင့် မှိုရောဂါကာကွယ်ရန် ကာဘူဖူရန် (Carbofuran) (သို့) ကော့ပါး",
            dosageAndRatio = "တစ်ဧကလျှင် မြေဩဇာနှုန်းထားအတိုင်း ထွန်စက်ဖြင့် ထယ်ထိုးစဉ် မြေကြီးထဲသို့ သေချာစွာ ရောမွှေထည့်ပါ။",
            importantNotes = "မြေကြီး အစိုဓာတ် အသင့်အတင့် ရှိချိန်တွင် မြေခံထည့်ခြင်းက အမြစ်တွယ်အား အကောင်းဆုံး ဖြစ်စေသည်။"
        ),
        GrowthStageInfo(
            stageTitle = "အဆင့် ၂ - အပင်ပေါက်စနှင့် အပင်ငယ်အရွယ်",
            timeDuration = "စိုက်ပျိုးပြီး (၁၀) ရက် မှ (၃၀) ရက်အတွင်း",
            fertilizerRecommendation = "ယူရီးယား (Urea) မြေဩဇာ",
            pesticideRecommendation = "ရွက်လိပ်ပိုး၊ ပင်စည်ထိုးပိုးနှင့် ပင်စိမ်းပိုး (Thrips)",
            dosageAndRatio = "ယူရီးယား တစ်ဧကလျှင် (၁၅-၂၀) ကီလိုဂရမ်နှုန်းဖြင့် အစိုဓာတ်ရှိစဉ် ကျွေးပါ။ ပိုးသတ်ဆေးအနေဖြင့် (၁၀) လီတာဗူးလျှင် ဆေးရည် (၁၅-၂၀) မီလီလီတာ နှုန်းဖြင့် ညနေပိုင်းတွင် ဖျန်းပါ။",
            importantNotes = "ပေါင်းသင်မြေဆွခြင်းကို မဖြစ်မနေ ပြုလုပ်ပေးပါ။ နေ့ခင်းပူပြင်းချိန် ဆေးဖျန်းခြင်း လုံးဝမလုပ်ရ။"
        ),
        GrowthStageInfo(
            stageTitle = "အဆင့် ၃ - အပင်ကြီးထွားချိန်နှင့် ကိုင်းဖြာအရွက်ထွက်ချိန်",
            timeDuration = "စိုက်ပျိုးပြီး (၃၀) ရက် မှ (၆၀) ရက်အတွင်း",
            fertilizerRecommendation = "ယူရီးယား (Urea) နှင့် ပိုတက်ရှ် (Potash) ရောစပ်ကျွေးခြင်း",
            pesticideRecommendation = "အရွက်စားပိုး၊ ရွက်ခြောက်မှိုရောဂါ (Fungicide - Mancozeb)",
            dosageAndRatio = "ယူရီးယား (၂၅) ကီလိုဂရမ် + ပိုတက်ရှ် (၁၅) ကီလိုဂရမ်ကို အပင်ရင်းတွင် ဘောင်ဆွဲကျွေးပါ။ မှိုသတ်ဆေးကို ညွှန်းပါအတိုင်း (၁၀) ရက်ခြား တစ်ကြိမ် ဖျန်းပါ။",
            importantNotes = "အပင်လေဝင်လေထွက် ကောင်းမွန်စေရန်နှင့် ရေဝပ်ခြင်း မရှိစေရန် အထူးဂရုစိုက်ပါ။"
        ),
        GrowthStageInfo(
            stageTitle = "အဆင့် ၄ - ပန်းပွင့်ချိန်နှင့် အသီးတင်ချိန် / အနှံထွက်ချိန်",
            timeDuration = "စိုက်ပျိုးပြီး (၆၀) ရက် မှ (၉၀) ရက်အတွင်း",
            fertilizerRecommendation = "ပိုတက်ရှ် (Potash) နှင့် ကယ်လ်ဆီယမ်နိုက်ထရိတ်",
            pesticideRecommendation = "သီးစားပိုး၊ ပန်းပွင့်စုပ်ပိုးနှင့် မှိုရောဂါကာကွယ်ဆေး",
            dosageAndRatio = "တစ်ဧကလျှင် ပိုတက်ရှ် (၂၀) ကီလိုဂရမ်နှုန်းဖြင့် အစိုဓာတ်ရှိစဉ် ကျွေးပါ။ ဆေးဖျန်းရာတွင် အဆတိုးနှုန်း (ဆေးညွှန်းအတိုင်း တိကျစွာ) ဖြင့်သာ ဖျန်းပါ။",
            importantNotes = "ပန်းပွင့်ချိန်တွင် ရေအလွန်အမင်း ငတ်ခြင်း သို့မဟုတ် ရေဝပ်ခြင်း မဖြစ်စေရန် ထိန်းသိမ်းပါ။"
        ),
        GrowthStageInfo(
            stageTitle = "အဆင့် ၅ - အသီးရင့်မှည့်ချိန်နှင့် ရိတ်သိမ်းခါနီး",
            timeDuration = "ရိတ်သိမ်းရန် (၂) ပတ် အလို",
            fertilizerRecommendation = "မြေဩဇာကျွေးခြင်း လုံးဝရပ်တန့်ပါ",
            pesticideRecommendation = "ပိုးသတ်ဆေးဖျန်းခြင်း ရပ်တန့်ပါ (Withdrawal period)",
            dosageAndRatio = "ဆေးကြွင်းဆေးကျန် ကင်းစင်စေရန် ရိတ်သိမ်းရန် (၁၅) ရက်အလိုမှစ၍ မည်သည့်ဆေးမှ မဖျန်းရပါ။",
            importantNotes = "စပါး/သီးနှံများ ရွှေဝါရောင်သန်းပြီး အစိုဓာတ် အသင့်အတင့်ရှိချိန်တွင် အချိန်မီ ရိတ်သိမ်းပါ။"
        )
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = if (currentLang == AppLanguage.PAO) "အပင်သက်တမ်းအလိုက် အာဟာရနှင့် ဆေးဖျန်းလမ်းညွှန်" else "📈 အပင်သက်တမ်းအလိုက် ကြီးထွားမှုနှင့် ဆေးဖျန်းလမ်းညွှန်", fontWeight = FontWeight.Bold, fontSize = 16.sp) },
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
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.Timeline, contentDescription = null, tint = MaterialTheme.colorScheme.secondary, modifier = Modifier.size(36.dp))
                        Spacer(modifier = Modifier.width(16.dp))
                        Column {
                            Text(text = "အပင်ကြီးထွားမှုအဆင့် (၅) ဆင့်", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = MaterialTheme.colorScheme.onSecondaryContainer)
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(text = "သက်တမ်းအလိုက် မြေဩဇာနှင့် ပိုးသတ်ဆေး အချိုးအစား တိကျစွာ သုံးစွဲနည်း။", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.8f))
                        }
                    }
                }
            }

            items(stages) { stage ->
                GrowthStageCard(stage = stage)
            }
        }
    }
}

@Composable
fun GrowthStageCard(stage: GrowthStageInfo) {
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
                Text(text = stage.stageTitle, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = MaterialTheme.colorScheme.primary)
            }
            Badge { Text(text = stage.timeDuration, fontSize = 11.sp) }

            Divider()

            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(text = "🌱 သင့်လျော်သော မြေဩဇာ -", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text(text = stage.fertilizerRecommendation, fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurface)

                Spacer(modifier = Modifier.height(2.dp))
                Text(text = "🛡️ ပိုးသတ်ဆေး / မှိုသတ်ဆေး -", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = MaterialTheme.colorScheme.error)
                Text(text = stage.pesticideRecommendation, fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurface)

                Spacer(modifier = Modifier.height(2.dp))
                Text(text = "⚖️ သုံးစွဲရမည့် အချိုးအစားနှင့် အချိန် -", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text(text = stage.dosageAndRatio, fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurface)

                Spacer(modifier = Modifier.height(2.dp))
                Card(
                    shape = RoundedCornerShape(8.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerHighest)
                ) {
                    Text(
                        text = "💡 မှတ်ချက် - ${stage.importantNotes}",
                        modifier = Modifier.padding(10.dp),
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}
