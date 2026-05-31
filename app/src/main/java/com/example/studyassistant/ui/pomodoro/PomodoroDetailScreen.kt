package com.example.studyassistant.ui.pomodoro

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.text.KeyboardOptions
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.studyassistant.service.WhiteNoiseType
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun PomodoroDetailScreen(
    navController: NavController,
    viewModel: PomodoroViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    var showSettingsDialog by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("番茄钟") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "返回")
                    }
                },
                actions = {
                    IconButton(onClick = { showSettingsDialog = true }) {
                        Icon(Icons.Default.Settings, contentDescription = "设置")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(32.dp))

            // 计时器圆环
            Box(
                modifier = Modifier.size(250.dp),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(
                    progress = if (uiState.totalTime > 0) {
                        uiState.timeRemaining.toFloat() / uiState.totalTime
                    } else 0f,
                    modifier = Modifier.fillMaxSize(),
                    strokeWidth = 12.dp,
                    trackColor = MaterialTheme.colorScheme.surfaceVariant
                )

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = formatTime(uiState.timeRemaining),
                        style = MaterialTheme.typography.displayLarge,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = when (uiState.state) {
                            PomodoroState.FOCUS -> "专注中"
                            PomodoroState.SHORT_BREAK -> "短休息"
                            PomodoroState.LONG_BREAK -> "长休息"
                            PomodoroState.PAUSED -> "已暂停"
                            PomodoroState.IDLE -> "准备开始"
                        },
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // 循环指示器
            Row(
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier.fillMaxWidth()
            ) {
                val activeColor = MaterialTheme.colorScheme.primary
                val inactiveColor = MaterialTheme.colorScheme.surfaceVariant
                repeat(uiState.cycles) { index ->
                    Box(
                        modifier = Modifier
                            .size(12.dp)
                            .clip(CircleShape)
                            .padding(horizontal = 2.dp)
                            .let {
                                if (index < uiState.currentCycle) {
                                    it.then(
                                        Modifier.size(12.dp)
                                    )
                                } else it
                            }
                    ) {
                        Canvas(modifier = Modifier.fillMaxSize()) {
                            drawCircle(
                                color = if (index < uiState.currentCycle) {
                                    activeColor
                                } else {
                                    inactiveColor
                                }
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // 控制按钮
            Row(
                horizontalArrangement = Arrangement.SpaceEvenly,
                modifier = Modifier.fillMaxWidth()
            ) {
                when (uiState.state) {
                    PomodoroState.IDLE -> {
                        Button(
                            onClick = { viewModel.startFocus() },
                            modifier = Modifier.size(80.dp),
                            shape = CircleShape
                        ) {
                            Icon(
                                Icons.Default.PlayArrow,
                                contentDescription = "开始",
                                modifier = Modifier.size(40.dp)
                            )
                        }
                    }
                    PomodoroState.FOCUS, PomodoroState.SHORT_BREAK, PomodoroState.LONG_BREAK -> {
                        Button(
                            onClick = { viewModel.pause() },
                            modifier = Modifier.size(80.dp),
                            shape = CircleShape,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.secondary
                            )
                        ) {
                            Icon(
                                Icons.Default.Pause,
                                contentDescription = "暂停",
                                modifier = Modifier.size(40.dp)
                            )
                        }
                        Button(
                            onClick = { viewModel.stop() },
                            modifier = Modifier.size(80.dp),
                            shape = CircleShape,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.error
                            )
                        ) {
                            Icon(
                                Icons.Default.Stop,
                                contentDescription = "停止",
                                modifier = Modifier.size(40.dp)
                            )
                        }
                    }
                    PomodoroState.PAUSED -> {
                        Button(
                            onClick = { viewModel.resume() },
                            modifier = Modifier.size(80.dp),
                            shape = CircleShape
                        ) {
                            Icon(
                                Icons.Default.PlayArrow,
                                contentDescription = "继续",
                                modifier = Modifier.size(40.dp)
                            )
                        }
                        Button(
                            onClick = { viewModel.stop() },
                            modifier = Modifier.size(80.dp),
                            shape = CircleShape,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.error
                            )
                        ) {
                            Icon(
                                Icons.Default.Stop,
                                contentDescription = "停止",
                                modifier = Modifier.size(40.dp)
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // 白噪音控制
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { navController.navigate(com.example.studyassistant.ui.navigation.Screen.WhiteNoiseSetting.route) }
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        Icons.Default.MusicNote,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.width(16.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "白噪音",
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text(
                            text = if (uiState.whiteNoiseEnabled) {
                                "正在播放: ${uiState.selectedWhiteNoise.displayName}"
                            } else {
                                "点击选择白噪音类型"
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Switch(
                        checked = uiState.whiteNoiseEnabled,
                        onCheckedChange = { viewModel.toggleWhiteNoise() }
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Icon(
                        Icons.Default.ChevronRight,
                        contentDescription = "更多",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // 统计信息
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                StatCard("今日完成", "${uiState.completedCount}")
                StatCard("当前循环", "${uiState.currentCycle}/${uiState.cycles}")
            }
        }
    }

    // 设置对话框
    if (showSettingsDialog) {
        PomodoroSettingsDialog(
            onDismiss = { showSettingsDialog = false },
            onConfirm = { focusDuration, breakDuration, cycles ->
                viewModel.updateSettings(focusDuration, breakDuration, cycles)
                showSettingsDialog = false
            }
        )
    }
}

@Composable
fun StatCard(label: String, value: String) {
    Card {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = label,
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}

fun formatTime(millis: Long): String {
    val seconds = (millis / 1000) % 60
    val minutes = (millis / (1000 * 60)) % 60
    val hours = millis / (1000 * 60 * 60)
    return if (hours > 0) {
        String.format("%d:%02d:%02d", hours, minutes, seconds)
    } else {
        String.format("%02d:%02d", minutes, seconds)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PomodoroSettingsDialog(
    onDismiss: () -> Unit,
    onConfirm: (Int, Int, Int) -> Unit
) {
    var focusDuration by remember { mutableStateOf("25") }
    var breakDuration by remember { mutableStateOf("5") }
    var cycles by remember { mutableStateOf("4") }
    var focusError by remember { mutableStateOf<String?>(null) }
    var breakError by remember { mutableStateOf<String?>(null) }
    var cyclesError by remember { mutableStateOf<String?>(null) }

    fun validateFocus(value: String): String? {
        val num = value.toIntOrNull() ?: return if (value.isBlank()) "不能为空" else "请输入数字"
        return when {
            num < 1 -> "最小1分钟"
            num > 120 -> "最大120分钟"
            else -> null
        }
    }

    fun validateBreak(value: String): String? {
        val num = value.toIntOrNull() ?: return if (value.isBlank()) "不能为空" else "请输入数字"
        return when {
            num < 1 -> "最小1分钟"
            num > 60 -> "最大60分钟"
            else -> null
        }
    }

    fun validateCycles(value: String): String? {
        val num = value.toIntOrNull() ?: return if (value.isBlank()) "不能为空" else "请输入数字"
        return when {
            num < 1 -> "最少1次"
            num > 20 -> "最多20次"
            else -> null
        }
    }

    val isValid = focusError == null && breakError == null && cyclesError == null
            && focusDuration.isNotBlank() && breakDuration.isNotBlank() && cycles.isNotBlank()

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("番茄钟设置") },
        text = {
            Column {
                OutlinedTextField(
                    value = focusDuration,
                    onValueChange = { focusDuration = it.filter { c -> c.isDigit() }; focusError = validateFocus(focusDuration) },
                    label = { Text("专注时长（分钟）") },
                    isError = focusError != null,
                    supportingText = focusError?.let { { Text(it) } },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = breakDuration,
                    onValueChange = { breakDuration = it.filter { c -> c.isDigit() }; breakError = validateBreak(breakDuration) },
                    label = { Text("休息时长（分钟）") },
                    isError = breakError != null,
                    supportingText = breakError?.let { { Text(it) } },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = cycles,
                    onValueChange = { cycles = it.filter { c -> c.isDigit() }; cyclesError = validateCycles(cycles) },
                    label = { Text("循环次数") },
                    isError = cyclesError != null,
                    supportingText = cyclesError?.let { { Text(it) } },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    val focus = focusDuration.toIntOrNull() ?: 25
                    val brk = breakDuration.toIntOrNull() ?: 5
                    val cyc = cycles.toIntOrNull() ?: 4
                    onConfirm(focus, brk, cyc)
                },
                enabled = isValid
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
