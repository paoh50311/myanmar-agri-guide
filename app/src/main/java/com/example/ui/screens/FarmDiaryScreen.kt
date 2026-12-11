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
import com.example.data.FarmDiaryEntity
import com.example.viewmodel.AgriViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FarmDiaryScreen(
    viewModel: AgriViewModel,
    currentLang: AppLanguage,
    onBack: () -> Unit
) {
    val diaryEntries by viewModel.diaryEntries.collectAsState(initial = emptyList())
    var showAddDialog by remember { mutableStateOf(false) }

    var cropName by remember { mutableStateOf("") }
    var activityTitle by remember { mutableStateOf("") }
    var date by remember { mutableStateOf("ယနေ့") }
    var notes by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = AppStrings.get(currentLang, "nav_diary"), fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.surface)
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { showAddDialog = true },
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add Task")
            }
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(MaterialTheme.colorScheme.surfaceContainerLow)
        ) {
            if (diaryEntries.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Icon(Icons.Default.Book, contentDescription = null, modifier = Modifier.size(64.dp), tint = MaterialTheme.colorScheme.primary.copy(alpha = 0.5f))
                        Text(text = "ယာခင်းမှတ်စုများ မရှိသေးပါ။", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 14.sp)
                        Text(text = "+ ခလုတ်ကိုနှိပ်၍ မှတ်တမ်းအသစ်ထည့်ပါ။", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 12.sp)
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(diaryEntries) { entry ->
                        DiaryCard(
                            entry = entry,
                            onToggle = { viewModel.toggleDiaryCompletion(entry) },
                            onDelete = { viewModel.deleteDiaryEntry(entry) }
                        )
                    }
                }
            }

            if (showAddDialog) {
                AlertDialog(
                    onDismissRequest = { showAddDialog = false },
                    title = { Text(text = AppStrings.get(currentLang, "add_task")) },
                    text = {
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            OutlinedTextField(
                                value = cropName,
                                onValueChange = { cropName = it },
                                label = { Text(text = AppStrings.get(currentLang, "crop_name_hint")) },
                                singleLine = true
                            )
                            OutlinedTextField(
                                value = activityTitle,
                                onValueChange = { activityTitle = it },
                                label = { Text(text = AppStrings.get(currentLang, "task_title_hint")) },
                                singleLine = true
                            )
                            OutlinedTextField(
                                value = date,
                                onValueChange = { date = it },
                                label = { Text(text = "ရက်စွဲ") },
                                singleLine = true
                            )
                            OutlinedTextField(
                                value = notes,
                                onValueChange = { notes = it },
                                label = { Text(text = AppStrings.get(currentLang, "notes_hint")) }
                            )
                        }
                    },
                    confirmButton = {
                        Button(onClick = {
                            if (cropName.isNotBlank() && activityTitle.isNotBlank()) {
                                viewModel.addDiaryEntry(cropName, activityTitle, date, notes)
                                cropName = ""
                                activityTitle = ""
                                notes = ""
                                showAddDialog = false
                            }
                        }) {
                            Text(text = AppStrings.get(currentLang, "save"))
                        }
                    },
                    dismissButton = {
                        TextButton(onClick = { showAddDialog = false }) {
                            Text(text = AppStrings.get(currentLang, "cancel"))
                        }
                    }
                )
            }
        }
    }
}

@Composable
fun DiaryCard(
    entry: FarmDiaryEntity,
    onToggle: () -> Unit,
    onDelete: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Checkbox(checked = entry.isCompleted, onCheckedChange = { onToggle() })
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                    Text(text = entry.cropName, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary, fontSize = 14.sp)
                    Text(text = entry.date, fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                Text(text = entry.activityTitle, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = MaterialTheme.colorScheme.onSurface)
                if (entry.notes.isNotBlank()) {
                    Text(text = entry.notes, fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
            IconButton(onClick = onDelete) {
                Icon(Icons.Default.Delete, contentDescription = "Delete", tint = MaterialTheme.colorScheme.error)
            }
        }
    }
}
