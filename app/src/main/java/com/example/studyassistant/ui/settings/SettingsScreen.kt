package com.example.studyassistant.ui.settings

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.example.studyassistant.ui.navigation.Screen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    navController: NavController,
    viewModel: SettingsViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    var showClearDataDialog by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("设置") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "返回")
                    }
                }
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp)
        ) {
            item {
                SettingsSection("外观") {
                    SettingsItem(
                        icon = Icons.Default.Palette,
                        title = "主题设置",
                        subtitle = "自定义主题颜色和样式",
                        onClick = { navController.navigate(Screen.ThemeSettings.route) }
                    )
                    SettingsItem(
                        icon = Icons.Default.DarkMode,
                        title = "深色模式",
                        subtitle = if (uiState.followSystem) "跟随系统" else if (uiState.darkMode) "已开启" else "已关闭",
                        trailing = {
                            Switch(
                                checked = uiState.darkMode,
                                onCheckedChange = { viewModel.updateDarkMode(it) }
                            )
                        }
                    )
                }
            }

            item {
                SettingsSection("学习") {
                    SettingsItem(
                        icon = Icons.Default.Flag,
                        title = "学习目标",
                        subtitle = "设定每日学习目标",
                        onClick = { navController.navigate(Screen.GoalSetting.route) }
                    )
                    SettingsItem(
                        icon = Icons.Default.CalendarMonth,
                        title = "倒数日管理",
                        subtitle = "管理考试倒计时",
                        onClick = { navController.navigate(Screen.CountdownManage.route) }
                    )
                    SettingsItem(
                        icon = Icons.Default.MenuBook,
                        title = "词书选择",
                        subtitle = "选择背诵词库",
                        onClick = { navController.navigate(Screen.WordBookSelect.route) }
                    )
                }
            }

            item {
                SettingsSection("工具") {
                    SettingsItem(
                        icon = Icons.Default.MusicNote,
                        title = "白噪音设置",
                        subtitle = "选择环境音效",
                        onClick = { navController.navigate(Screen.WhiteNoiseSetting.route) }
                    )
                    SettingsItem(
                        icon = Icons.Default.Timer,
                        title = "番茄钟设置",
                        subtitle = "调整专注时长",
                        onClick = { navController.navigate(Screen.PomodoroDetail.route) }
                    )
                }
            }

            item {
                SettingsSection("数据") {
                    SettingsItem(
                        icon = Icons.Default.Backup,
                        title = "备份恢复",
                        subtitle = "数据备份与恢复",
                        onClick = { navController.navigate(Screen.BackupRestore.route) }
                    )
                    SettingsItem(
                        icon = Icons.Default.Delete,
                        title = "清除数据",
                        subtitle = "清除所有学习数据",
                        onClick = { showClearDataDialog = true }
                    )
                }
            }

            item {
                SettingsSection("关于") {
                    SettingsItem(
                        icon = Icons.Default.Info,
                        title = "关于",
                        subtitle = "版本 1.0.0",
                        onClick = { navController.navigate(Screen.About.route) }
                    )
                }
            }

            item {
                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }

    if (showClearDataDialog) {
        AlertDialog(
            onDismissRequest = { showClearDataDialog = false },
            title = { Text("清除数据") },
            text = { Text("确定要清除所有学习数据吗？此操作不可撤销。") },
            confirmButton = {
                TextButton(
                    onClick = {
                        showClearDataDialog = false
                    }
                ) {
                    Text("确定", color = MaterialTheme.colorScheme.error)
                }
            },
            dismissButton = {
                TextButton(onClick = { showClearDataDialog = false }) {
                    Text("取消")
                }
            }
        )
    }
}

@Composable
fun SettingsSection(
    title: String,
    content: @Composable () -> Unit
) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleSmall,
        color = MaterialTheme.colorScheme.primary,
        modifier = Modifier.padding(vertical = 8.dp)
    )
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column {
            content()
        }
    }
    Spacer(modifier = Modifier.height(16.dp))
}

@Composable
fun SettingsItem(
    icon: ImageVector,
    title: String,
    subtitle: String,
    onClick: (() -> Unit)? = null,
    trailing: @Composable (() -> Unit)? = null
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .then(if (onClick != null) Modifier.clickable { onClick() } else Modifier)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            modifier = Modifier.size(24.dp),
            tint = MaterialTheme.colorScheme.primary
        )
        Spacer(modifier = Modifier.width(16.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                fontWeight = FontWeight.Medium
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        trailing?.invoke() ?: Icon(
            imageVector = Icons.Default.ChevronRight,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
