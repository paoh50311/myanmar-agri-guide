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
import com.example.data.AgriTechRepository
import com.example.data.AgriTechTopic
import com.example.data.AppLanguage
import com.example.data.AppStrings

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdvancedTechScreen(
    currentLang: AppLanguage,
    onBack: () -> Unit
) {
    val topics = AgriTechRepository.topics

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = if (currentLang == AppLanguage.PAO) "အဆင့်မြင့် စိုက်ပျိုးနည်းပညာဖုံႏ" else "အဆင့်မြင့် စိုက်ပျိုးနည်းပညာများ", fontWeight = FontWeight.Bold) },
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
                        Icon(Icons.Default.Science, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(36.dp))
                        Spacer(modifier = Modifier.width(16.dp))
                        Column {
                            Text(text = "စမတ်စိုက်ပျိုးရေးနှင့် နည်းပညာသစ်များ", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = MaterialTheme.colorScheme.onPrimaryContainer)
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(text = "ရေသွင်းစနစ်၊ ဇီဝမြေဩဇာနှင့် ခေတ်မီစိုက်နည်းစနစ် အပြည့်အစုံ။", fontSize = 12.sp, color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f))
                        }
                    }
                }
            }

            items(topics) { topic ->
                TechTopicCard(topic = topic)
            }
        }
    }
}

@Composable
fun TechTopicCard(topic: AgriTechTopic) {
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
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Badge { Text(text = topic.category, fontSize = 11.sp) }
            }
            Text(text = topic.titleBurmese, fontWeight = FontWeight.Bold, fontSize = 18.sp, color = MaterialTheme.colorScheme.primary)
            Text(text = topic.summary, fontSize = 14.sp, color = MaterialTheme.colorScheme.onSurface)

            Divider()

            Text(text = "📝 ဆောင်ရွက်ရမည့် အဆင့်များ -", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
            topic.detailedSteps.forEach { step ->
                Text(text = step, fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurface, modifier = Modifier.padding(start = 8.dp))
            }

            Spacer(modifier = Modifier.height(2.dp))
            Text(text = "💡 ကျွမ်းကျင်သူ အကြံပြုချက် - ${topic.expertTips}", fontSize = 13.sp, color = MaterialTheme.colorScheme.secondary, fontWeight = FontWeight.Bold)

            // Prohibited Warnings highlighted in Red
            if (topic.prohibitedWarnings.isNotEmpty()) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.6f))
                ) {
                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(text = "⚠️ လုံးဝ မလုပ်သင့်သော အချက်များ (Warnings):", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = MaterialTheme.colorScheme.error)
                        topic.prohibitedWarnings.forEach { warning ->
                            Text(text = warning, fontSize = 12.sp, color = MaterialTheme.colorScheme.onErrorContainer, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}
