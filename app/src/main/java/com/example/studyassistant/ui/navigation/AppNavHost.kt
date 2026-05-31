package com.example.studyassistant.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.studyassistant.ui.home.HomeScreen
import com.example.studyassistant.ui.plan.PlanScreen
import com.example.studyassistant.ui.resource.ResourceScreen
import com.example.studyassistant.ui.profile.ProfileScreen
import com.example.studyassistant.ui.word.WordReciteScreen
import com.example.studyassistant.ui.exam.ExamPointScreen
import com.example.studyassistant.ui.exam.GeneralReciteScreen
import com.example.studyassistant.ui.pomodoro.PomodoroDetailScreen
import com.example.studyassistant.ui.plan.MistakeBookScreen
import com.example.studyassistant.ui.plan.WritingPadScreen
import com.example.studyassistant.ui.plan.MemoListScreen
import com.example.studyassistant.ui.plan.MemoDetailScreen
import com.example.studyassistant.ui.resource.FilePreviewScreen
import com.example.studyassistant.ui.resource.NoteEditorScreen
import com.example.studyassistant.ui.resource.ResourceViewModel
import com.example.studyassistant.ui.resource.UriStore
import com.example.studyassistant.ui.settings.SettingsScreen
import com.example.studyassistant.ui.settings.ThemeSettingsScreen
import com.example.studyassistant.ui.settings.GoalSettingScreen
import com.example.studyassistant.ui.settings.CountdownManageScreen
import com.example.studyassistant.ui.settings.WhiteNoiseSettingScreen
import com.example.studyassistant.ui.settings.WordBookSelectScreen
import com.example.studyassistant.ui.settings.BackupRestoreScreen
import com.example.studyassistant.ui.settings.AboutScreen

@Composable
fun AppNavHost(
    navController: NavHostController = rememberNavController(),
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route,
        modifier = modifier
    ) {
        // 底部导航栏页面
        composable(Screen.Home.route) {
            HomeScreen(navController = navController)
        }
        composable(Screen.Plan.route) {
            PlanScreen(navController = navController)
        }
        composable(Screen.Resource.route) {
            ResourceScreen(navController = navController)
        }
        composable(Screen.Profile.route) {
            ProfileScreen(navController = navController)
        }

        // 功能页面
        composable(Screen.WordRecite.route) {
            WordReciteScreen(navController = navController)
        }
        composable(
            route = Screen.ExamPoint.route,
            arguments = listOf(navArgument("subject") { type = NavType.StringType })
        ) { backStackEntry ->
            val subject = backStackEntry.arguments?.getString("subject") ?: ""
            ExamPointScreen(navController = navController, subject = subject)
        }
        composable(Screen.GeneralRecite.route) {
            GeneralReciteScreen(navController = navController)
        }
        composable(Screen.PomodoroDetail.route) {
            PomodoroDetailScreen(navController = navController)
        }
        composable(Screen.MistakeBook.route) {
            MistakeBookScreen(navController = navController)
        }
        composable(Screen.WritingPad.route) {
            WritingPadScreen(navController = navController)
        }
        composable(Screen.MemoList.route) {
            MemoListScreen(navController = navController)
        }
        composable(
            route = Screen.MemoDetail.route,
            arguments = listOf(navArgument("memoId") { type = NavType.LongType })
        ) { backStackEntry ->
            val memoId = backStackEntry.arguments?.getLong("memoId") ?: 0
            MemoDetailScreen(navController = navController, memoId = memoId)
        }
        composable(
            route = Screen.FilePreview.route,
            arguments = listOf(navArgument("uriKey") { type = NavType.StringType })
        ) { backStackEntry ->
            val uriKey = backStackEntry.arguments?.getString("uriKey") ?: ""
            val uri = UriStore.get(uriKey)
            if (uri != null) {
                FilePreviewScreen(navController = navController, uri = uri)
            }
        }
        composable(
            route = Screen.NoteEditor.route,
            arguments = listOf(navArgument("noteId") { type = NavType.LongType })
        ) { backStackEntry ->
            val noteId = backStackEntry.arguments?.getLong("noteId") ?: 0
            // Share the ResourceViewModel with the Resource screen
            val parentEntry = navController.getBackStackEntry(Screen.Resource.route)
            val resourceViewModel: ResourceViewModel = hiltViewModel(parentEntry)
            NoteEditorScreen(
                navController = navController,
                noteId = noteId,
                resourceRepository = resourceViewModel.getResourceRepository(),
                userRepository = resourceViewModel.getUserRepository()
            )
        }

        // 设置页面
        composable(Screen.Settings.route) {
            SettingsScreen(navController = navController)
        }
        composable(Screen.ThemeSettings.route) {
            ThemeSettingsScreen(navController = navController)
        }
        composable(Screen.GoalSetting.route) {
            GoalSettingScreen(navController = navController)
        }
        composable(Screen.CountdownManage.route) {
            CountdownManageScreen(navController = navController)
        }
        composable(Screen.WhiteNoiseSetting.route) {
            WhiteNoiseSettingScreen(navController = navController)
        }
        composable(Screen.WordBookSelect.route) {
            WordBookSelectScreen(navController = navController)
        }
        composable(Screen.BackupRestore.route) {
            BackupRestoreScreen(navController = navController)
        }
        composable(Screen.About.route) {
            AboutScreen(navController = navController)
        }
    }
}
