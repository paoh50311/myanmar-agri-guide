package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FertilizerGuideScreen(
    currentLang: AppLanguage,
    onBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = AppStrings.get(currentLang, "nav_fertilizer"), fontWeight = FontWeight.Bold) },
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
                InfoCard(
                    title = "🌾 မြေဩဇာ အဓိက အမျိုးအစားများနှင့် အသုံးပြုပုံ",
                    content = "၁။ ယူရီးယား (Urea - N 46%): အပင်ကြီးထွားမှု၊ အရွက်နှင့် ပင်စည်သန်မာစေရန် အဓိကအသုံးပြုသည်။ အပင်ငယ်စဉ်နှင့် အပင်ကြီးထွားချိန်များတွင် အခါခွဲ၍ကျွေးပါ။\n\n" +
                        "၂။ တီစူပါ (TSP - P 46%): အမြစ်သန်မာစေရန်၊ ပန်းပွင့်နှင့် အသီးတင်အားကောင်းစေရန် မြေခံအဖြစ် ထွန်ယက်စဉ် ထည့်သွင်းရသည်။\n\n" +
                        "၃။ ပိုတက်ရှ် (Potash - K 60%): အသီးထွက်နှုန်းကောင်းစေရန်၊ စေ့တင်းစေရန်နှင့် ရောဂါဒဏ်ခံနိုင်ရည်ရှိစေရန် အနှံထွက်ခါနီးနှင့် ပန်းပွင့်ချိန်တွင် သုံးသည်။\n\n" +
                        "၄။ နွားချေးဆွေး / မြေဆွေး: မြေဆီလွှာဖွဲ့စည်းပုံ ကောင်းမွန်စေရန်နှင့် အော်ဂဲနစ်ဓာတ်ဖြည့်တင်းရန် တစ်ဧကလျှင် (၁-၂) လှည်းနှုန်းဖြင့် မြေပြင်ချိန်တွင် ထည့်ပါ။"
                )
            }

            item {
                InfoCard(
                    title = "🧪 အပင်ဖျန်းဆေးနှင့် ပိုးသတ်ဆေး လုံခြုံရေးနှင့် သုံးစွဲနည်း",
                    content = "၁။ အချိန်မှန်ဖျန်းပါ - နံနက်စောစော သို့မဟုတ် ညနေပိုင်း (နေအေးချိန်) တွင် ဖျန်းခြင်းဖြင့် ဆေးအငွေ့ပျံခြင်းမှ ကာကွယ်နိုင်ပြီး အပင်မှ စုပ်ယူမှုကို အကောင်းဆုံးဖြစ်စေသည်။\n\n" +
                        "၂။ လေတိုက်ခတ်မှုကို သတိပြုပါ - လေတိုက်ခတ်သည့်ဘက်သို့ မျက်နှာမူ၍ ဖျန်းဆရာ ဖြစ်သည်။\n\n" +
                        "၃။ ကိုယ်ရေးကာကွယ်ရေး (PPE) - မျက်နှာဖုံး (Mask)၊ လက်အိတ်နှင့် မျက်မှန်တို့ကို မဖြစ်မနေ တပ်ဆင်ပါ။\n\n" +
                        "၄။ ပမာဏတိကျပါ - ဆေးညွှန်းပါ အဆတိုးနှုန်းအတိုင်းသာ ဖျန်းပါ။"
                )
            }

            // Warning Section: Things that should NOT be done (Highlighted in Red)
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer)
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Warning, contentDescription = null, tint = MaterialTheme.colorScheme.error)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "⚠️ လုံးဝ (လုံးဝ) မလုပ်သင့်သည့် အချက်များ",
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp,
                                color = MaterialTheme.colorScheme.error
                            )
                        }
                        Divider(color = MaterialTheme.colorScheme.error.copy(alpha = 0.3f))
                        Text(
                            text = "❌ နေ့ခင်းကြောင်တောင် နေပူရှိန်ပြင်းချိန်တွင် ပိုးသတ်ဆေးဖျန်းခြင်း (အပင်များ ညှိုးခြောက်ခြင်းနှင့် ဆေးအငွေ့လွန်ကဲခြင်း ဖြစ်စေနိုင်သည်)။\n\n" +
                                "❌ ညွှန်းထားသည့် ပမာဏထက် ဆေးအဆတိုးပိုသုံးခြင်း (အပင်အရွက်များ လောင်ကျွမ်းခြင်းနှင့် အသီးများ ပျက်စီးစေခြင်း ဖြစ်စေသည်)။\n\n" +
                                "❌ ကိုယ်ရေးကာကွယ်ရေး (လက်အိတ်၊ မျက်နှာဖုံး) မပါဘဲ ပိုးသတ်ဆေးဖျန်းခြင်း (အဆိပ်သင့်နိုင်သည်)။\n\n" +
                                "❌ မြေကြီးခြောက်သွေ့နေစဉ် ယူရီးယားမြေဩဇာကို ချက်ချင်းကြဲပက်ခြင်း (အငွေ့ပျံဆုံးရှုံးမှု များစေသည်)။",
                            fontSize = 14.sp,
                            color = MaterialTheme.colorScheme.onErrorContainer,
                            fontWeight = FontWeight.Bold,
                            lineHeight = 22.sp
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun InfoCard(title: String, content: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text(text = title, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = MaterialTheme.colorScheme.primary)
            Divider()
            Text(text = content, fontSize = 14.sp, color = MaterialTheme.colorScheme.onSurface, lineHeight = 22.sp)
        }
    }
}
