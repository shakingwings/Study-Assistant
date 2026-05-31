package com.example.studyassistant.ui.home

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.example.studyassistant.ui.navigation.Screen

data class FunctionItem(
    val title: String,
    val icon: ImageVector,
    val route: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    navController: NavController,
    viewModel: HomeViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    val functionItems = listOf(
        FunctionItem("单词背诵", Icons.Default.MenuBook, Screen.WordRecite.route),
        FunctionItem("考点速记", Icons.Default.Lightbulb, Screen.ExamPoint.createRoute("默认")),
        FunctionItem("错题记录", Icons.Default.Error, Screen.MistakeBook.route),
        FunctionItem("备忘录", Icons.Default.StickyNote2, Screen.MemoList.route)
    )

    Scaffold(
        topBar = {
            Surface(
                tonalElevation = 3.dp,
                shadowElevation = 2.dp
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .padding(horizontal = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "研途",
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.titleLarge
                    )
                    Spacer(modifier = Modifier.weight(1f))
                    ExamModeDropdown(
                        currentMode = uiState.examMode,
                        customName = uiState.customExamName,
                        onModeChange = { mode -> viewModel.switchExamMode(mode) },
                        onCustomNameSet = { name -> viewModel.setCustomExamName(name) }
                    )
                }
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Spacer(modifier = Modifier.height(12.dp))

            // 考试倒计时
            ExamCountdown(
                daysRemaining = uiState.daysRemaining,
                examMode = uiState.examMode,
                customExamName = uiState.customExamName,
                totalCheckInDays = uiState.totalCheckInDays,
                onClick = { navController.navigate(Screen.CountdownManage.route) }
            )

            Spacer(modifier = Modifier.height(16.dp))

            // 打卡按钮 - 未打卡时显示
            if (!uiState.isCheckedIn) {
                CheckInButton(
                    isCheckedIn = false,
                    consecutiveDays = uiState.consecutiveDays,
                    onCheckIn = { viewModel.checkIn() }
                )
                Spacer(modifier = Modifier.height(16.dp))
            }

            // 番茄钟组件
            PomodoroWidget(
                completedCount = uiState.pomodoroCount,
                onClick = { navController.navigate(Screen.PomodoroDetail.route) }
            )

            Spacer(modifier = Modifier.height(16.dp))

            // 今日学习目标
            TodayGoalWidget(
                todayGoal = uiState.todayGoal,
                todayStudyMinutes = uiState.todayStudyMinutes,
                todayWordCount = uiState.todayWordCount
            )

            Spacer(modifier = Modifier.height(16.dp))

            // 快捷功能宫格
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.height(200.dp),
                userScrollEnabled = false
            ) {
                items(functionItems) { item ->
                    FunctionCard(
                        title = item.title,
                        icon = item.icon,
                        onClick = { navController.navigate(item.route) }
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // 今日数据统计
            TodayStatsCard(
                studyMinutes = uiState.todayStudyMinutes,
                wordCount = uiState.todayWordCount,
                taskRate = uiState.taskCompletionRate
            )
        }
    }
}

@Composable
fun ExamModeDropdown(
    currentMode: String,
    customName: String?,
    onModeChange: (String) -> Unit,
    onCustomNameSet: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
    var showCustomDialog by remember { mutableStateOf(false) }
    val modes = listOf("考研", "考公", "自定义")

    val displayText = if (currentMode == "自定义" && !customName.isNullOrBlank()) customName else currentMode

    Box {
        TextButton(onClick = { expanded = true }) {
            Text(displayText)
            Icon(Icons.Default.ArrowDropDown, contentDescription = null)
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            modes.forEach { mode ->
                DropdownMenuItem(
                    text = { Text(mode) },
                    onClick = {
                        expanded = false
                        if (mode == "自定义") {
                            showCustomDialog = true
                        } else {
                            onModeChange(mode)
                        }
                    }
                )
            }
        }
    }

    if (showCustomDialog) {
        CustomExamNameDialog(
            initialName = customName ?: "",
            onConfirm = { name ->
                onModeChange("自定义")
                onCustomNameSet(name)
                showCustomDialog = false
            },
            onDismiss = { showCustomDialog = false }
        )
    }
}

@Composable
fun CustomExamNameDialog(
    initialName: String,
    onConfirm: (String) -> Unit,
    onDismiss: () -> Unit
) {
    var name by remember { mutableStateOf(initialName) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("自定义考试模式") },
        text = {
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("考试名称") },
                placeholder = { Text("如：考编、考资格证...") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
        },
        confirmButton = {
            TextButton(
                onClick = { onConfirm(name.trim()) },
                enabled = name.isNotBlank()
            ) {
                Text("确定")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("取消")
            }
        }
    )
}

@Composable
fun ExamCountdown(
    daysRemaining: Int,
    examMode: String,
    customExamName: String? = null,
    totalCheckInDays: Int = 0,
    onClick: () -> Unit = {}
) {
    val displayName = if (examMode == "自定义" && !customExamName.isNullOrBlank()) customExamName else examMode
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "${displayName}倒计时",
                style = MaterialTheme.typography.titleMedium
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "${daysRemaining}天",
                style = MaterialTheme.typography.displayLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(4.dp))
            if (totalCheckInDays > 0) {
                Text(
                    text = "已打卡${totalCheckInDays}天",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
fun CheckInButton(
    isCheckedIn: Boolean,
    consecutiveDays: Int,
    onCheckIn: () -> Unit
) {
    val scale by animateFloatAsState(
        targetValue = if (isCheckedIn) 0.95f else 1f,
        animationSpec = spring(dampingRatio = 0.6f)
    )

    Box(
        modifier = Modifier.fillMaxWidth(),
        contentAlignment = Alignment.Center
    ) {
        Button(
            onClick = { if (!isCheckedIn) onCheckIn() },
            modifier = Modifier
                .size(120.dp)
                .shadow(8.dp, CircleShape)
                .clip(CircleShape),
            colors = ButtonDefaults.buttonColors(
                containerColor = if (isCheckedIn) MaterialTheme.colorScheme.secondary
                else MaterialTheme.colorScheme.primary
            ),
            enabled = !isCheckedIn
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(
                    imageVector = if (isCheckedIn) Icons.Default.CheckCircle else Icons.Default.RadioButtonUnchecked,
                    contentDescription = null,
                    modifier = Modifier.size(40.dp)
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = if (isCheckedIn) "已打卡" else "打卡",
                    fontWeight = FontWeight.Bold
                )
            }
        }

        if (consecutiveDays > 0) {
            Text(
                text = "连续${consecutiveDays}天",
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .offset(y = 24.dp)
                    .background(
                        MaterialTheme.colorScheme.surfaceVariant,
                        RoundedCornerShape(4.dp)
                    )
                    .padding(horizontal = 8.dp, vertical = 2.dp)
            )
        }
    }
}

@Composable
fun PomodoroWidget(
    completedCount: Int,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.Timer,
                contentDescription = null,
                modifier = Modifier.size(40.dp),
                tint = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "番茄钟",
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = "今日已完成 $completedCount 个",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
            Icon(
                imageVector = Icons.Default.PlayArrow,
                contentDescription = "开始",
                modifier = Modifier.size(48.dp),
                tint = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Composable
fun TodayGoalWidget(
    todayGoal: Any?,
    todayStudyMinutes: Int,
    todayWordCount: Int
) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Text(
                text = "今日目标",
                style = MaterialTheme.typography.titleMedium
            )
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                GoalItem("学习时长", "${todayStudyMinutes}分钟")
                GoalItem("背词数量", "${todayWordCount}词")
                GoalItem("任务完成", "进行中")
            }
        }
    }
}

@Composable
fun GoalItem(label: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = value,
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall
        )
    }
}

@Composable
fun FunctionCard(
    title: String,
    icon: ImageVector,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier.size(36.dp),
                tint = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.bodyMedium,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
fun TodayStatsCard(
    studyMinutes: Int,
    wordCount: Int,
    taskRate: Float
) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            StatItem("学习时长", "${studyMinutes}分钟")
            StatItem("背词数量", "${wordCount}词")
            StatItem("任务完成", "${(taskRate * 100).toInt()}%")
        }
    }
}

@Composable
fun StatItem(label: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = value,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall
        )
    }
}
