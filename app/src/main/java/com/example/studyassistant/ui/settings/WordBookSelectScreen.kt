package com.example.studyassistant.ui.settings

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController

data class WordBook(
    val id: String,
    val name: String,
    val wordCount: Int,
    val description: String,
    val isCustom: Boolean = false
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WordBookSelectScreen(
    navController: NavController,
    viewModel: WordBookViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    var showImportDialog by remember { mutableStateOf(false) }
    var pendingUri by remember { mutableStateOf<Uri?>(null) }

    val wordBooks = remember {
        listOf(
            WordBook("graduate_english", "考研英语词汇", 5500, "考研英语大纲词汇"),
            WordBook("cet4", "四级词汇", 4500, "大学英语四级词汇"),
            WordBook("cet6", "六级词汇", 6000, "大学英语六级词汇"),
            WordBook("civil_service", "公考高频词", 3000, "公务员考试高频词汇"),
            WordBook("toefl", "托福词汇", 8000, "托福考试核心词汇"),
            WordBook("ielts", "雅思词汇", 7000, "雅思考试核心词汇")
        )
    }

    val filePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri: Uri? ->
        uri?.let {
            pendingUri = it
            showImportDialog = true
        }
    }

    LaunchedEffect(uiState.importMessage) {
        // Auto-dismiss after showing
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("词书选择") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "返回")
                    }
                },
                actions = {
                    IconButton(onClick = {
                        filePickerLauncher.launch(arrayOf("text/plain", "text/csv", "text/comma-separated-values"))
                    }) {
                        Icon(Icons.Default.FileUpload, contentDescription = "导入")
                    }
                }
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            item {
                Text(
                    text = "系统词书",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(8.dp))
            }

            items(wordBooks) { book ->
                WordBookItem(
                    book = book,
                    isSelected = uiState.selectedBook == book.id,
                    onClick = { viewModel.selectBook(book.id) }
                )
                Spacer(modifier = Modifier.height(8.dp))
            }

            item {
                Spacer(modifier = Modifier.height(16.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "自定义词书",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    TextButton(onClick = {
                        filePickerLauncher.launch(arrayOf("text/plain", "text/csv", "text/comma-separated-values"))
                    }) {
                        Icon(Icons.Default.Add, contentDescription = null)
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("导入")
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))
            }

            if (uiState.customBooks.isEmpty()) {
                item {
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(32.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("暂无自定义词书，点击右上角导入")
                        }
                    }
                }
            } else {
                items(uiState.customBooks) { book ->
                    WordBookItem(
                        book = book,
                        isSelected = uiState.selectedBook == book.id,
                        onClick = { viewModel.selectBook(book.id) }
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                }
            }
        }
    }

    if (showImportDialog) {
        ImportWordBookDialog(
            onDismiss = {
                showImportDialog = false
                pendingUri = null
            },
            onConfirm = { name, description ->
                pendingUri?.let { uri ->
                    viewModel.importWordsFromUri(uri, name, description)
                }
                showImportDialog = false
                pendingUri = null
            }
        )
    }

    uiState.importMessage?.let { msg ->
        AlertDialog(
            onDismissRequest = { viewModel.clearImportMessage() },
            title = { Text(if (msg.startsWith("成功")) "导入成功" else "导入提示") },
            text = { Text(msg) },
            confirmButton = {
                TextButton(onClick = { viewModel.clearImportMessage() }) {
                    Text("确定")
                }
            }
        )
    }
}

@Composable
fun WordBookItem(
    book: WordBook,
    isSelected: Boolean,
    onClick: () -> Unit,
    onDelete: (() -> Unit)? = null
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected) MaterialTheme.colorScheme.primaryContainer
            else MaterialTheme.colorScheme.surface
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = if (book.isCustom) Icons.Default.Description else Icons.Default.MenuBook,
                contentDescription = null,
                modifier = Modifier.size(40.dp),
                tint = if (isSelected) MaterialTheme.colorScheme.primary
                else MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = book.name,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "${book.wordCount}词 · ${book.description}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            if (isSelected) {
                Icon(
                    Icons.Default.CheckCircle,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary
                )
            }
            if (onDelete != null) {
                IconButton(onClick = onDelete) {
                    Icon(
                        Icons.Default.Delete,
                        contentDescription = "删除",
                        tint = MaterialTheme.colorScheme.error
                    )
                }
            }
        }
    }
}

@Composable
fun ImportWordBookDialog(
    onDismiss: () -> Unit,
    onConfirm: (String, String) -> Unit
) {
    var name by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("导入词书") },
        text = {
            Column {
                Text(
                    text = "支持TXT/CSV格式，每行一个单词：\n单词 释义\n或: 单词,释义",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(16.dp))
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("词书名称") },
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    label = { Text("描述") },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            TextButton(
                onClick = { onConfirm(name, description) },
                enabled = name.isNotBlank()
            ) {
                Text("导入")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("取消")
            }
        }
    )
}
