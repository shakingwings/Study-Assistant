package com.example.studyassistant.ui.navigation

sealed class Screen(val route: String) {
    // 底部导航栏页面
    object Home : Screen("home")
    object Plan : Screen("plan")
    object Resource : Screen("resource")
    object Profile : Screen("profile")

    // 功能页面
    object WordRecite : Screen("word_recite")
    object ExamPoint : Screen("exam_point/{subject}") {
        fun createRoute(subject: String) = "exam_point/$subject"
    }
    object GeneralRecite : Screen("general_recite")
    object PomodoroDetail : Screen("pomodoro_detail")
    object MistakeBook : Screen("mistake_book")
    object WritingPad : Screen("writing_pad")
    object MemoList : Screen("memo_list")
    object MemoDetail : Screen("memo_detail/{memoId}") {
        fun createRoute(memoId: Long) = "memo_detail/$memoId"
    }
    object FilePreview : Screen("file_preview/{uriKey}") {
        fun createRoute(uriKey: String) = "file_preview/$uriKey"
    }
    object NoteEditor : Screen("note_editor/{noteId}") {
        fun createRoute(noteId: Long) = "note_editor/$noteId"
    }

    // 设置页面
    object Settings : Screen("settings")
    object ThemeSettings : Screen("theme_settings")
    object GoalSetting : Screen("goal_setting")
    object CountdownManage : Screen("countdown_manage")
    object WhiteNoiseSetting : Screen("white_noise_setting")
    object WordBookSelect : Screen("word_book_select")
    object BackupRestore : Screen("backup_restore")
    object About : Screen("about")
}
