package com.example.studyassistant.ui.plan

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
import com.example.studyassistant.data.local.entity.MistakeQuestion

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MistakeBookScreen(
    navController: NavController,
    viewModel: MistakeBookViewModel = hiltViewModel()
) {
    var showAddDialog by remember { mutableStateOf(false) }
    val subjects = listOf("全部", "数学", "英语", "政治", "专业课")
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    var selectedMistake by remember { mutableStateOf<MistakeQuestion?>(null) }

    val filteredMistakes = if (uiState.selectedSubject == "全部") uiState.mistakes
    else uiState.mistakes.filter { it.subject == uiState.selectedSubject }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("错题本") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "返回")
                    }
                },
                actions = {
                    IconButton(onClick = { showAddDialog = true }) {
                        Icon(Icons.Default.Add, contentDescription = "添加错题")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // 科目筛选
            ScrollableTabRow(
                selectedTabIndex = subjects.indexOf(uiState.selectedSubject),
                modifier = Modifier.fillMaxWidth()
            ) {
                subjects.forEach { subject ->
                    Tab(
                        selected = uiState.selectedSubject == subject,
                        onClick = { viewModel.selectSubject(subject) },
                        text = { Text(subject) }
                    )
                }
            }

            if (filteredMistakes.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(32.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(
                            Icons.Default.Error,
                            contentDescription = null,
                            modifier = Modifier.size(64.dp),
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Text("暂无错题，点击右上角添加")
                    }
                }
            } else {
                // 错题列表
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp)
                ) {
                    items(filteredMistakes, key = { it.id }) { mistake ->
                        MistakeItem(
                            subject = mistake.subject,
                            question = mistake.questionContent,
                            answer = mistake.answer,
                            onClick = { selectedMistake = mistake },
                            onDelete = { viewModel.deleteMistake(mistake) }
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                    }
                }
            }
        }
    }

    // 添加错题对话框
    if (showAddDialog) {
        AddMistakeDialog(
            onDismiss = { showAddDialog = false },
            onConfirm = { subject, question, answer, analysis ->
                viewModel.addMistake(subject, question, answer, analysis)
                showAddDialog = false
            }
        )
    }

    // 查看详情对话框
    selectedMistake?.let { mistake ->
        AlertDialog(
            onDismissRequest = { selectedMistake = null },
            title = { Text("${mistake.subject} - 错题详情") },
            text = {
                Column {
                    Text("题目：${mistake.questionContent}")
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("答案：${mistake.answer}")
                    if (!mistake.analysis.isNullOrBlank()) {
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("解析：${mistake.analysis}")
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { selectedMistake = null }) {
                    Text("关闭")
                }
            }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MistakeItem(
    subject: String,
    question: String,
    answer: String,
    onClick: () -> Unit,
    onDelete: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                AssistChip(
                    onClick = { },
                    label = { Text(subject) }
                )
                IconButton(onClick = onDelete) {
                    Icon(
                        Icons.Default.Delete,
                        contentDescription = "删除",
                        tint = MaterialTheme.colorScheme.error
                    )
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = question,
                fontWeight = FontWeight.Bold,
                maxLines = 2
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "答案：$answer",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddMistakeDialog(
    onDismiss: () -> Unit,
    onConfirm: (String, String, String, String?) -> Unit
) {
    var subject by remember { mutableStateOf("数学") }
    var question by remember { mutableStateOf("") }
    var answer by remember { mutableStateOf("") }
    var analysis by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("添加错题") },
        text = {
            Column {
                // 科目选择
                var expanded by remember { mutableStateOf(false) }
                val subjects = listOf("数学", "英语", "政治", "专业课")

                ExposedDropdownMenuBox(
                    expanded = expanded,
                    onExpandedChange = { expanded = it }
                ) {
                    OutlinedTextField(
                        value = subject,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("科目") },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .menuAnchor()
                    )
                    ExposedDropdownMenu(
                        expanded = expanded,
                        onDismissRequest = { expanded = false }
                    ) {
                        subjects.forEach { item ->
                            DropdownMenuItem(
                                text = { Text(item) },
                                onClick = {
                                    subject = item
                                    expanded = false
                                }
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = question,
                    onValueChange = { question = it },
                    label = { Text("题目内容") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(120.dp),
                    maxLines = 5
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = answer,
                    onValueChange = { answer = it },
                    label = { Text("正确答案") },
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = analysis,
                    onValueChange = { analysis = it },
                    label = { Text("解析（可选）") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(80.dp),
                    maxLines = 3
                )
            }
        },
        confirmButton = {
            TextButton(
                onClick = { onConfirm(subject, question, answer, analysis.ifBlank { null }) },
                enabled = question.isNotBlank() && answer.isNotBlank()
            ) {
                Text("添加")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("取消")
            }
        }
    )
}
