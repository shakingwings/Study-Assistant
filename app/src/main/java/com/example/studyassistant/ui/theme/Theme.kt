package com.example.studyassistant.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

data class AppTheme(
    val id: String,
    val name: String,
    val primaryColor: Color,
    val secondaryColor: Color,
    val backgroundColor: Color,
    val surfaceColor: Color,
    val isDark: Boolean = false
)

object PresetThemes {
    val DEFAULT_PURPLE = AppTheme(
        id = "default_purple",
        name = "默认紫",
        primaryColor = PurplePrimary,
        secondaryColor = PurpleSecondary,
        backgroundColor = PurpleBackground,
        surfaceColor = PurpleSurface
    )

    val FRESH_GREEN = AppTheme(
        id = "fresh_green",
        name = "清新绿",
        primaryColor = GreenPrimary,
        secondaryColor = GreenSecondary,
        backgroundColor = GreenBackground,
        surfaceColor = GreenSurface
    )

    val HEALING_BLUE = AppTheme(
        id = "healing_blue",
        name = "治愈蓝",
        primaryColor = BluePrimary,
        secondaryColor = BlueSecondary,
        backgroundColor = BlueBackground,
        surfaceColor = BlueSurface
    )

    val VIBRANT_ORANGE = AppTheme(
        id = "vibrant_orange",
        name = "活力橙",
        primaryColor = OrangePrimary,
        secondaryColor = OrangeSecondary,
        backgroundColor = OrangeBackground,
        surfaceColor = OrangeSurface
    )

    val SAKURA_PINK = AppTheme(
        id = "sakura_pink",
        name = "樱花粉",
        primaryColor = PinkPrimary,
        secondaryColor = PinkSecondary,
        backgroundColor = PinkBackground,
        surfaceColor = PinkSurface
    )

    val DARK_GOLD = AppTheme(
        id = "dark_gold",
        name = "暗夜金",
        primaryColor = DarkGoldPrimary,
        secondaryColor = DarkGoldSecondary,
        backgroundColor = DarkGoldBackground,
        surfaceColor = DarkGoldSurface,
        isDark = true
    )

    val MORANDI = AppTheme(
        id = "morandi",
        name = "莫兰迪",
        primaryColor = MorandiPrimary,
        secondaryColor = MorandiSecondary,
        backgroundColor = MorandiBackground,
        surfaceColor = MorandiSurface
    )

    val MONO = AppTheme(
        id = "mono",
        name = "极简黑白",
        primaryColor = MonoPrimary,
        secondaryColor = MonoSecondary,
        backgroundColor = MonoBackground,
        surfaceColor = MonoSurface
    )

    val allThemes = listOf(
        DEFAULT_PURPLE, FRESH_GREEN, HEALING_BLUE, VIBRANT_ORANGE,
        SAKURA_PINK, DARK_GOLD, MORANDI, MONO
    )

    fun getThemeById(id: String): AppTheme {
        return allThemes.find { it.id == id } ?: DEFAULT_PURPLE
    }
}

@Composable
fun StudyAssistantTheme(
    themeId: String = "default_purple",
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val theme = PresetThemes.getThemeById(themeId)
    val useDarkTheme = theme.isDark || darkTheme

    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (useDarkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        useDarkTheme -> darkColorScheme(
            primary = theme.primaryColor,
            secondary = theme.secondaryColor,
            background = theme.backgroundColor,
            surface = theme.surfaceColor,
            onPrimary = Color.White,
            onSecondary = Color.Black,
            onBackground = Color.White,
            onSurface = Color.White
        )
        else -> lightColorScheme(
            primary = theme.primaryColor,
            secondary = theme.secondaryColor,
            background = theme.backgroundColor,
            surface = theme.surfaceColor,
            onPrimary = Color.White,
            onSecondary = Color.Black,
            onBackground = Color.Black,
            onSurface = Color.Black
        )
    }

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = theme.primaryColor.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !useDarkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = androidx.compose.material3.Typography(),
        content = content
    )
}
