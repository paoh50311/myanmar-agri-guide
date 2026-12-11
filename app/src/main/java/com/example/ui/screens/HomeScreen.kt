package com.example.ui.screens

import android.content.Intent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.AppLanguage
import com.example.data.AppStrings
import com.example.ui.theme.ThemeMode

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    currentLang: AppLanguage,
    currentThemeMode: ThemeMode,
    onLanguageChange: (AppLanguage) -> Unit,
    onThemeChange: (ThemeMode) -> Unit,
    onNavigate: (String) -> Unit
) {
    var showThemeDialog by remember { mutableStateOf(false) }
    var showAboutDialog by remember { mutableStateOf(false) }
    val context = LocalContext.current

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = AppStrings.get(currentLang, "app_title"),
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp
                        )
                        Text(
                            text = AppStrings.get(currentLang, "subtitle"),
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                actions = {
                    // Theme Switcher Button
                    IconButton(onClick = { showThemeDialog = true }) {
                        Icon(
                            imageVector = when (currentThemeMode) {
                                ThemeMode.LIGHT -> Icons.Default.LightMode
                                ThemeMode.DARK -> Icons.Default.DarkMode
                                ThemeMode.SYSTEM -> Icons.Default.BrightnessAuto
                            },
                            contentDescription = "Change Theme",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }

                    // Language Switcher Chip
                    Row(
                        modifier = Modifier
                            .padding(end = 12.dp)
                            .clip(RoundedCornerShape(20.dp))
                            .background(MaterialTheme.colorScheme.primaryContainer)
                            .padding(horizontal = 4.dp, vertical = 2.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        TextButton(
                            onClick = { onLanguageChange(AppLanguage.MYANMAR) },
                            colors = ButtonDefaults.textButtonColors(
                                contentColor = if (currentLang == AppLanguage.MYANMAR)
                                    MaterialTheme.colorScheme.onPrimaryContainer
                                else
                                    MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        ) {
                            Text("မြန်မာ", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                        }
                        TextButton(
                            onClick = { onLanguageChange(AppLanguage.PAO) },
                            colors = ButtonDefaults.textButtonColors(
                                contentColor = if (currentLang == AppLanguage.PAO)
                                    MaterialTheme.colorScheme.onPrimaryContainer
                                else
                                    MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        ) {
                            Text("ပအိုဝ်း", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            MaterialTheme.colorScheme.surface,
                            MaterialTheme.colorScheme.surfaceContainerLow
                        )
                    )
                )
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Hero Banner Card
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.primary
                        ),
                        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(20.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "ရေးသားသူ - ခွန်အေးထွန်း",
                                    color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.9f),
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "စိုက်ပျိုးချိန်ပြက္ခဒိန်နှင့် အပင်သက်တမ်းအလိုက် အာဟာရလမ်းညွှန်",
                                    color = MaterialTheme.colorScheme.onPrimary,
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                Button(
                                    onClick = { onNavigate("ai_doctor") },
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = MaterialTheme.colorScheme.surface,
                                        contentColor = MaterialTheme.colorScheme.primary
                                    ),
                                    shape = RoundedCornerShape(12.dp)
                                ) {
                                    Icon(Icons.Default.SmartToy, contentDescription = null, modifier = Modifier.size(16.dp))
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(text = AppStrings.get(currentLang, "nav_ai"), fontSize = 12.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                            Box(
                                modifier = Modifier
                                    .size(70.dp)
                                    .clip(CircleShape)
                                    .background(MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.2f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    Icons.Default.Eco,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onPrimary,
                                    modifier = Modifier.size(36.dp)
                                )
                            }
                        }
                    }
                }

                item { Spacer(modifier = Modifier.height(2.dp)) }

                // Menu Grid Section Header
                item {
                    Text(
                        text = "🌱 တောင်သူသုံး အဓိက လမ်းညွှန်များနှင့် မီနူးများ",
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }

                // 1. Crop Calendar Feature Card
                item {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onNavigate("crop_calendar") },
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(20.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(50.dp)
                                    .clip(CircleShape)
                                    .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.2f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(Icons.Default.DateRange, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(28.dp))
                            }
                            Spacer(modifier = Modifier.width(16.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "📅 စိုက်ပျိုးချိန် ပြက္ခဒိန် (Crop Calendar)",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 15.sp,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = "ရာသီဥတုနှင့် သင့်လျော်သော သီးနှံအကောင်းဆုံး စိုက်ပျိုးချိန်များ",
                                    fontSize = 12.sp,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f)
                                )
                            }
                            Icon(Icons.Default.ChevronRight, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                        }
                    }
                }

                // 2. Growth Stage Guide Feature Card
                item {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onNavigate("growth_stage_guide") },
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer),
                        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(20.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(50.dp)
                                    .clip(CircleShape)
                                    .background(MaterialTheme.colorScheme.secondary.copy(alpha = 0.2f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(Icons.Default.Timeline, contentDescription = null, tint = MaterialTheme.colorScheme.secondary, modifier = Modifier.size(28.dp))
                            }
                            Spacer(modifier = Modifier.width(16.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "📈 အပင်သက်တမ်းအလိုက် အာဟာရနှင့် ဆေးဖျန်းလမ်းညွှန်",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 15.sp,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = "ကြီးထွားမှုအဆင့် (၅) ဆင့်အလိုက် မြေဩဇာနှင့် ဆေးဖျန်းနှုန်းထားများ",
                                    fontSize = 12.sp,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.8f)
                                )
                            }
                            Icon(Icons.Default.ChevronRight, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
                        }
                    }
                }

                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        FeatureCard(
                            modifier = Modifier.weight(1f),
                            title = "သီးနှံမျိုးစုံစာရင်း",
                            subtitle = "သီးနှံအလိုက် စိုက်နည်းများ",
                            icon = Icons.Default.Grass,
                            color = MaterialTheme.colorScheme.tertiaryContainer,
                            onClick = { onNavigate("crop_list") }
                        )
                        FeatureCard(
                            modifier = Modifier.weight(1f),
                            title = AppStrings.get(currentLang, "nav_ai"),
                            subtitle = "Gemini AI ဆရာဝန်",
                            icon = Icons.Default.Psychology,
                            color = MaterialTheme.colorScheme.surfaceContainerHighest,
                            onClick = { onNavigate("ai_doctor") }
                        )
                    }
                }

                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        FeatureCard(
                            modifier = Modifier.weight(1f),
                            title = "အဆင့်မြင့် နည်းပညာ",
                            subtitle = "စမတ်ရေသွင်းနှင့် မာလ်ချင်း",
                            icon = Icons.Default.Agriculture,
                            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f),
                            onClick = { onNavigate("advanced_tech") }
                        )
                        FeatureCard(
                            modifier = Modifier.weight(1f),
                            title = AppStrings.get(currentLang, "nav_diary"),
                            subtitle = "ယာခင်းမှတ်စု မှတ်တမ်း",
                            icon = Icons.Default.Book,
                            color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.6f),
                            onClick = { onNavigate("farm_diary") }
                        )
                    }
                }

                // Share, Download & Author Actions Section
                item {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "📲 အက်ပ်ဆိုင်ရာ လုပ်ဆောင်ချက်များ",
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }

                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Button(
                            onClick = {
                                val sendIntent = Intent().apply {
                                    action = Intent.ACTION_SEND
                                    putExtra(Intent.EXTRA_TEXT, "မြန်မာ့စိုက်ပျိုးရေး လမ်းညွှန် အက်ပ်။ ရေးသားသူ - ခွန်အေးထွန်း")
                                    type = "text/plain"
                                }
                                val shareIntent = Intent.createChooser(sendIntent, "APK မျှဝေရန်")
                                context.startActivity(shareIntent)
                            },
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Icon(Icons.Default.Share, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(text = AppStrings.get(currentLang, "nav_share"), fontSize = 12.sp)
                        }

                        OutlinedButton(
                            onClick = {
                                val sendIntent = Intent().apply {
                                    action = Intent.ACTION_SEND
                                    putExtra(Intent.EXTRA_TEXT, "GitHub Release မှတဆင့် မြန်မာ့စိုက်ပျိုးရေး အက်ပ်ကို ဒေါင်းလုဒ်လုပ်ပါ။")
                                    type = "text/plain"
                                }
                                context.startActivity(Intent.createChooser(sendIntent, "ဒေါင်းလုဒ်လင့်ခ်"))
                            },
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Icon(Icons.Default.Download, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(text = AppStrings.get(currentLang, "nav_download"), fontSize = 12.sp)
                        }
                    }
                }

                item {
                    OutlinedButton(
                        onClick = { showAboutDialog = true },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = MaterialTheme.colorScheme.primary)
                    ) {
                        Icon(Icons.Default.Info, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(text = "ℹ️ ရေးသားသူ အကြောင်း (ခွန်အေးထွန်း)", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }

            // Theme Selection Dialog
            if (showThemeDialog) {
                AlertDialog(
                    onDismissRequest = { showThemeDialog = false },
                    title = { Text(text = "အပြင်အဆင် ရွေးချယ်ရန် (Theme)") },
                    text = {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            ThemeOptionRow(
                                title = "Light Mode (အလင်း)",
                                selected = currentThemeMode == ThemeMode.LIGHT,
                                onClick = { onThemeChange(ThemeMode.LIGHT); showThemeDialog = false }
                            )
                            ThemeOptionRow(
                                title = "Dark Mode (အမှောင်)",
                                selected = currentThemeMode == ThemeMode.DARK,
                                onClick = { onThemeChange(ThemeMode.DARK); showThemeDialog = false }
                            )
                            ThemeOptionRow(
                                title = "System Default (စနစ်မူလ)",
                                selected = currentThemeMode == ThemeMode.SYSTEM,
                                onClick = { onThemeChange(ThemeMode.SYSTEM); showThemeDialog = false }
                            )
                        }
                    },
                    confirmButton = {
                        TextButton(onClick = { showThemeDialog = false }) {
                            Text("ပိတ်မည်")
                        }
                    }
                )
            }

            // About Author Dialog
            if (showAboutDialog) {
                AlertDialog(
                    onDismissRequest = { showAboutDialog = false },
                    title = { Text(text = "ဆော့ဝဲရေးသားသူ အကြောင်း", fontWeight = FontWeight.Bold) },
                    text = {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(text = "အက်ပ်အမည် - မြန်မာ့စိုက်ပျိုးရေး လမ်းညွှန်", fontWeight = FontWeight.Bold)
                            Text(text = "ရေးသားသူ - ခွန်အေးထွန်း (Khun Aye Htun)")
                            Text(text = "ရည်ရွယ်ချက် - မြန်မာနိုင်ငံနှင့် ဒေသတွင်း တောင်သူလယ်သမားကြီးများအတွက် သီးနှံစိုက်ပျိုးနည်းများ၊ မြေဩဇာ၊ ပိုးသတ်ဆေးနှင့် AI အပင်ဆရာဝန် အကြံပြုချက်များကို တစ်နေရာတည်းတွင် လွယ်ကူစွာ ကြည့်ရှုအသုံးပြုနိုင်ရန် ရေးသားထုတ်ဝေထားပါသည်။")
                        }
                    },
                    confirmButton = {
                        Button(onClick = { showAboutDialog = false }) {
                            Text("ပိတ်မည်")
                        }
                    }
                )
            }
        }
    }
}

@Composable
fun ThemeOptionRow(title: String, selected: Boolean, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = title, fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal)
        RadioButton(selected = selected, onClick = onClick)
    }
}

@Composable
fun FeatureCard(
    modifier: Modifier = Modifier,
    title: String,
    subtitle: String,
    icon: ImageVector,
    color: Color,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier
            .height(150.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = color),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.6f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
            }
            Column {
                Text(
                    text = title,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = subtitle,
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2
                )
            }
        }
    }
}
