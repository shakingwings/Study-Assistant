package com.example.studyassistant.ui.profile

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
fun ProfileScreen(
    navController: NavController,
    viewModel: ProfileViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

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
                        text = "我的",
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.titleLarge
                    )
                    Spacer(modifier = Modifier.weight(1f))
                    IconButton(onClick = { navController.navigate(Screen.Settings.route) }) {
                        Icon(Icons.Default.Settings, contentDescription = "设置")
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
            // 学习数据统计
            item {
                Text(
                    text = "学习数据",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    StatCard("打卡天数", "${uiState.checkInDays}天")
                    StatCard("学习时长", "${uiState.studyMinutes / 60}小时")
                    StatCard("背词量", "${uiState.wordCount}词")
                    StatCard("番茄钟", "${uiState.pomodoroCount}个")
                }
                Spacer(modifier = Modifier.height(16.dp))
            }

            // 快捷功能
            item {
                Text(
                    text = "快捷功能",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(8.dp))
            }

            item {
                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column {
                        QuickFunctionItem(
                            icon = Icons.Default.Palette,
                            title = "主题设置",
                            onClick = { navController.navigate(Screen.ThemeSettings.route) }
                        )
                        QuickFunctionItem(
                            icon = Icons.Default.MusicNote,
                            title = "白噪音设置",
                            onClick = { navController.navigate(Screen.WhiteNoiseSetting.route) }
                        )
                        QuickFunctionItem(
                            icon = Icons.Default.Flag,
                            title = "学习目标",
                            onClick = { navController.navigate(Screen.GoalSetting.route) }
                        )
                        QuickFunctionItem(
                            icon = Icons.Default.CalendarMonth,
                            title = "倒数日管理",
                            onClick = { navController.navigate(Screen.CountdownManage.route) }
                        )
                        QuickFunctionItem(
                            icon = Icons.Default.MenuBook,
                            title = "词书选择",
                            onClick = { navController.navigate(Screen.WordBookSelect.route) }
                        )
                        QuickFunctionItem(
                            icon = Icons.Default.Backup,
                            title = "备份恢复",
                            onClick = { navController.navigate(Screen.BackupRestore.route) }
                        )
                        QuickFunctionItem(
                            icon = Icons.Default.Info,
                            title = "关于",
                            onClick = { navController.navigate(Screen.About.route) }
                        )
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }
}

@Composable
fun QuickFunctionItem(
    icon: ImageVector,
    title: String,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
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
        Text(
            text = title,
            modifier = Modifier.weight(1f)
        )
        Icon(
            imageVector = Icons.Default.ChevronRight,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
fun StatCard(label: String, value: String) {
    Card(
        modifier = Modifier.width(80.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.titleMedium,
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
