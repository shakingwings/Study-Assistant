package com.example.studyassistant.ui.plan

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.example.studyassistant.data.local.entity.Countdown
import com.example.studyassistant.data.local.entity.Task
import com.example.studyassistant.ui.navigation.Screen
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
fun PlanScreen(
    navController: NavController,
    viewModel: PlanViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    var showAddDialog by remember { mutableStateOf(false) }
    var addDialogDate by remember { mutableStateOf("") }
    var taskToDelete by remember { mutableStateOf<Task?>(null) }
    var countdownToDelete by remember { mutableStateOf<Countdown?>(null) }
    var taskMenuIndex by remember { mutableIntStateOf(-1) }
    var countdownMenuIndex by remember { mutableIntStateOf(-1) }
    var taskToEdit by remember { mutableStateOf<Task?>(null) }

    Scaffold(
        topBar = {
            Surface(tonalElevation = 3.dp, shadowElevation = 2.dp) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .padding(horizontal = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "待办事项",
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.titleLarge
                    )
                    Spacer(modifier = Modifier.weight(1f))
                    IconButton(onClick = {
                        addDialogDate = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())
                        showAddDialog = true
                    }) {
                        Icon(Icons.Default.Add, contentDescription = "添加待办")
                    }
                }
            }
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp)
        ) {
            item { Spacer(modifier = Modifier.height(12.dp)) }
            // 月历
            item {
                MonthCalendar(
                    year = uiState.selectedYear,
                    month = uiState.selectedMonth,
                    onPrevMonth = {
                        var y = uiState.selectedYear
                        var m = uiState.selectedMonth - 1
                        if (m < 1) { m = 12; y-- }
                        viewModel.switchMonth(y, m)
                    },
                    onNextMonth = {
                        var y = uiState.selectedYear
                        var m = uiState.selectedMonth + 1
                        if (m > 12) { m = 1; y++ }
                        viewModel.switchMonth(y, m)
                    },
                    onDateClick = { date ->
                        addDialogDate = date
                        showAddDialog = true
                    }
                )
                Spacer(modifier = Modifier.height(16.dp))
            }

            // 待办事项标题
            item {
                Text(
                    text = "待办事项",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(8.dp))
            }

            if (uiState.allTasks.isEmpty()) {
                item {
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Text(
                            text = "暂无待办，点击右上角或日历添加",
                            modifier = Modifier.padding(16.dp),
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            } else {
                itemsIndexed(uiState.allTasks) { index, task ->
                    Box {
                        TaskItem(
                            task = task,
                            number = index + 1,
                            onLongClick = { taskMenuIndex = index }
                        )

                        DropdownMenu(
                            expanded = taskMenuIndex == index,
                            onDismissRequest = { taskMenuIndex = -1 }
                        ) {
                            DropdownMenuItem(
                                text = { Text(if (task.isCompleted) "标记未完成" else "已完成") },
                                onClick = {
                                    taskMenuIndex = -1
                                    viewModel.toggleTaskCompletion(task)
                                },
                                leadingIcon = {
                                    Icon(
                                        if (task.isCompleted) Icons.Default.RadioButtonUnchecked else Icons.Default.CheckCircle,
                                        contentDescription = null
                                    )
                                }
                            )
                            DropdownMenuItem(
                                text = { Text("编辑") },
                                onClick = {
                                    taskMenuIndex = -1
                                    taskToEdit = task
                                },
                                leadingIcon = { Icon(Icons.Default.Edit, contentDescription = null) }
                            )
                            if (index > 0) {
                                DropdownMenuItem(
                                    text = { Text("上移") },
                                    onClick = {
                                        taskMenuIndex = -1
                                        viewModel.moveTask(task, -1)
                                    },
                                    leadingIcon = { Icon(Icons.Default.ArrowUpward, contentDescription = null) }
                                )
                            }
                            if (index < uiState.allTasks.size - 1) {
                                DropdownMenuItem(
                                    text = { Text("下移") },
                                    onClick = {
                                        taskMenuIndex = -1
                                        viewModel.moveTask(task, 1)
                                    },
                                    leadingIcon = { Icon(Icons.Default.ArrowDownward, contentDescription = null) }
                                )
                            }
                            DropdownMenuItem(
                                text = { Text("删除") },
                                onClick = {
                                    taskMenuIndex = -1
                                    taskToDelete = task
                                },
                                leadingIcon = { Icon(Icons.Default.Delete, contentDescription = null, tint = MaterialTheme.colorScheme.error) }
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                }
            }

            // 倒数日安排
            if (uiState.countdowns.isNotEmpty()) {
                item {
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = "倒数日安排",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                }

                itemsIndexed(uiState.countdowns.take(3)) { index, countdown ->
                    val today = Calendar.getInstance().apply {
                        set(Calendar.HOUR_OF_DAY, 0)
                        set(Calendar.MINUTE, 0)
                        set(Calendar.SECOND, 0)
                        set(Calendar.MILLISECOND, 0)
                    }.timeInMillis
                    val daysRemaining = ((countdown.targetDate - today) / (24 * 60 * 60 * 1000)).toInt()

                    Box {
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .combinedClickable(
                                    onClick = { navController.navigate(Screen.CountdownManage.route) },
                                    onLongClick = { countdownMenuIndex = index }
                                ),
                            colors = CardDefaults.cardColors(
                                containerColor = if (countdown.isExamDate)
                                    MaterialTheme.colorScheme.primaryContainer
                                else MaterialTheme.colorScheme.surfaceVariant
                            )
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(text = countdown.title, fontWeight = FontWeight.Bold)
                                    Text(
                                        text = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
                                            .format(Date(countdown.targetDate)),
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Text(
                                        text = "$daysRemaining",
                                        style = MaterialTheme.typography.headlineSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = if (daysRemaining < 30) MaterialTheme.colorScheme.error
                                        else MaterialTheme.colorScheme.primary
                                    )
                                    Text(text = "天", style = MaterialTheme.typography.bodySmall)
                                }
                            }
                        }

                        // 长按菜单
                        DropdownMenu(
                            expanded = countdownMenuIndex == index,
                            onDismissRequest = { countdownMenuIndex = -1 }
                        ) {
                            DropdownMenuItem(
                                text = { Text("删除") },
                                onClick = {
                                    countdownMenuIndex = -1
                                    countdownToDelete = countdown
                                },
                                leadingIcon = { Icon(Icons.Default.Delete, contentDescription = null, tint = MaterialTheme.colorScheme.error) }
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                }

                item {
                    TextButton(
                        onClick = { navController.navigate(Screen.CountdownManage.route) }
                    ) {
                        Text("查看全部倒数日")
                    }
                }
            }
        }
    }

    // 添加待办对话框
    if (showAddDialog) {
        AddTaskDialog(
            selectedDate = addDialogDate,
            onDismiss = { showAddDialog = false },
            onConfirm = { title, description, priority ->
                viewModel.addTask(title, addDialogDate, description, priority)
                showAddDialog = false
            }
        )
    }

    // 删除待办确认对话框
    taskToDelete?.let { task ->
        AlertDialog(
            onDismissRequest = { taskToDelete = null },
            title = { Text("确认删除") },
            text = { Text("确定要删除待办「${task.title}」吗？") },
            confirmButton = {
                TextButton(onClick = {
                    viewModel.deleteTask(task)
                    taskToDelete = null
                }) {
                    Text("删除", color = MaterialTheme.colorScheme.error)
                }
            },
            dismissButton = {
                TextButton(onClick = { taskToDelete = null }) {
                    Text("取消")
                }
            }
        )
    }

    // 删除倒数日确认对话框
    countdownToDelete?.let { countdown ->
        AlertDialog(
            onDismissRequest = { countdownToDelete = null },
            title = { Text("确认删除") },
            text = { Text("确定要删除倒数日「${countdown.title}」吗？") },
            confirmButton = {
                TextButton(onClick = {
                    viewModel.deleteCountdown(countdown)
                    countdownToDelete = null
                }) {
                    Text("删除", color = MaterialTheme.colorScheme.error)
                }
            },
            dismissButton = {
                TextButton(onClick = { countdownToDelete = null }) {
                    Text("取消")
                }
            }
        )
    }

    // 编辑待办对话框
    taskToEdit?.let { task ->
        EditTaskDialog(
            task = task,
            onDismiss = { taskToEdit = null },
            onConfirm = { title, description, priority ->
                viewModel.updateTask(task.copy(title = title, description = description, priority = priority))
                taskToEdit = null
            }
        )
    }
}

@Composable
fun MonthCalendar(
    year: Int,
    month: Int,
    onPrevMonth: () -> Unit,
    onNextMonth: () -> Unit,
    onDateClick: (String) -> Unit
) {
    val todayStr = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())

    val cal = Calendar.getInstance().apply {
        set(Calendar.YEAR, year)
        set(Calendar.MONTH, month - 1)
        set(Calendar.DAY_OF_MONTH, 1)
    }
    val daysInMonth = cal.getActualMaximum(Calendar.DAY_OF_MONTH)
    val firstDayOfWeek = cal.get(Calendar.DAY_OF_WEEK)
    val startOffset = (firstDayOfWeek + 5) % 7

    val weekDays = listOf("一", "二", "三", "四", "五", "六", "日")

    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onPrevMonth, modifier = Modifier.size(32.dp)) {
                    Icon(Icons.Default.ChevronLeft, contentDescription = "上月")
                }
                Text(
                    text = "${year}年${month}月",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold
                )
                IconButton(onClick = onNextMonth, modifier = Modifier.size(32.dp)) {
                    Icon(Icons.Default.ChevronRight, contentDescription = "下月")
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Row(modifier = Modifier.fillMaxWidth()) {
                weekDays.forEach { day ->
                    Text(
                        text = day,
                        modifier = Modifier.weight(1f),
                        textAlign = TextAlign.Center,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Spacer(modifier = Modifier.height(4.dp))

            val totalCells = startOffset + daysInMonth
            val rows = (totalCells + 6) / 7

            for (row in 0 until rows) {
                Row(modifier = Modifier.fillMaxWidth()) {
                    for (col in 0 until 7) {
                        val dayIndex = row * 7 + col - startOffset + 1
                        if (dayIndex in 1..daysInMonth) {
                            val dateStr = String.format("%04d-%02d-%02d", year, month, dayIndex)
                            val isToday = dateStr == todayStr

                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .aspectRatio(1f)
                                    .padding(2.dp)
                                    .clip(CircleShape)
                                    .background(
                                        if (isToday) MaterialTheme.colorScheme.primaryContainer
                                        else MaterialTheme.colorScheme.surface
                                    )
                                    .clickable { onDateClick(dateStr) },
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "$dayIndex",
                                    style = MaterialTheme.typography.bodySmall,
                                    fontWeight = if (isToday) FontWeight.Bold else FontWeight.Normal,
                                    color = if (isToday) MaterialTheme.colorScheme.onPrimaryContainer
                                    else MaterialTheme.colorScheme.onSurface
                                )
                            }
                        } else {
                            Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun TaskItem(
    task: Task,
    number: Int,
    onLongClick: () -> Unit
) {
    val today = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())
    val showDate = task.date != today
    val dateLabel = if (showDate) {
        try {
            val parts = task.date.split("-")
            " - ${parts[1].toInt()}月${parts[2].toInt()}日"
        } catch (e: Exception) {
            " - ${task.date}"
        }
    } else ""

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .combinedClickable(
                onClick = {},
                onLongClick = onLongClick
            )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "$number.",
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.width(32.dp)
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = task.title + dateLabel,
                    fontWeight = if (task.isCompleted) FontWeight.Normal else FontWeight.Bold,
                    color = if (task.isCompleted) MaterialTheme.colorScheme.onSurfaceVariant
                    else MaterialTheme.colorScheme.onSurface,
                    textDecoration = if (task.isCompleted) TextDecoration.LineThrough else null
                )
                task.description?.let {
                    Text(
                        text = it,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textDecoration = if (task.isCompleted) TextDecoration.LineThrough else null
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddTaskDialog(
    selectedDate: String,
    onDismiss: () -> Unit,
    onConfirm: (String, String?, Int) -> Unit
) {
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var priority by remember { mutableStateOf(0) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("添加待办 · $selectedDate") },
        text = {
            Column {
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("待办标题") },
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    label = { Text("描述（可选）") },
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text("优先级")
                Row {
                    listOf("低", "中", "高").forEachIndexed { index, label ->
                        FilterChip(
                            selected = priority == index,
                            onClick = { priority = index },
                            label = { Text(label) },
                            modifier = Modifier.padding(end = 8.dp)
                        )
                    }
                }
            }
        },
        confirmButton = {
            TextButton(
                onClick = { onConfirm(title, description.ifBlank { null }, priority) },
                enabled = title.isNotBlank()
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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditTaskDialog(
    task: Task,
    onDismiss: () -> Unit,
    onConfirm: (String, String?, Int) -> Unit
) {
    var title by remember { mutableStateOf(task.title) }
    var description by remember { mutableStateOf(task.description ?: "") }
    var priority by remember { mutableIntStateOf(task.priority) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("编辑待办") },
        text = {
            Column {
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("待办标题") },
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    label = { Text("描述（可选）") },
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text("优先级")
                Row {
                    listOf("低", "中", "高").forEachIndexed { index, label ->
                        FilterChip(
                            selected = priority == index,
                            onClick = { priority = index },
                            label = { Text(label) },
                            modifier = Modifier.padding(end = 8.dp)
                        )
                    }
                }
            }
        },
        confirmButton = {
            TextButton(
                onClick = { onConfirm(title, description.ifBlank { null }, priority) },
                enabled = title.isNotBlank()
            ) {
                Text("保存")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("取消")
            }
        }
    )
}
