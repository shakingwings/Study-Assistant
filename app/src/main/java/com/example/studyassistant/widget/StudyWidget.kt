package com.example.studyassistant.widget

import android.content.Context
import android.content.Intent
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.GlanceTheme
import androidx.glance.action.clickable
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.action.actionStartActivity
import androidx.glance.appwidget.provideContent
import androidx.glance.appwidget.cornerRadius
import androidx.glance.background
import androidx.glance.layout.Alignment
import androidx.glance.layout.Box
import androidx.glance.layout.Column
import androidx.glance.layout.Row
import androidx.glance.layout.Spacer
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.fillMaxWidth
import androidx.glance.layout.height
import androidx.glance.layout.padding
import androidx.glance.layout.width
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import androidx.glance.unit.ColorProvider
import com.example.studyassistant.MainActivity
import dagger.hilt.android.EntryPointAccessors

class StudyWidget : GlanceAppWidget() {

    override suspend fun provideGlance(context: Context, id: GlanceId) {
        val entryPoint = EntryPointAccessors.fromApplication(
            context.applicationContext,
            WidgetEntryPoint::class.java
        )
        val dataProvider = entryPoint.widgetDataProvider()
        val data = dataProvider.getData()

        provideContent {
            GlanceTheme {
                WidgetContent(data, context)
            }
        }
    }

    @Composable
    private fun WidgetContent(data: WidgetData, context: Context) {
        val intent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
        }

        val bgColor = ColorProvider(Color(0xFFF5F0FF))
        val accentColor = ColorProvider(Color(0xFF6750A4))
        val grayColor = ColorProvider(Color.Gray)

        Box(
            modifier = GlanceModifier
                .fillMaxSize()
                .cornerRadius(16.dp)
                .background(bgColor)
                .padding(12.dp)
                .clickable(actionStartActivity(intent))
        ) {
            Column(modifier = GlanceModifier.fillMaxSize()) {
                // 顶部：倒计时
                Row(
                    modifier = GlanceModifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "${data.daysUntilExam}",
                            style = TextStyle(
                                fontSize = 36.sp,
                                fontWeight = FontWeight.Bold,
                                color = accentColor
                            )
                        )
                        Text(
                            text = "天",
                            style = TextStyle(
                                fontSize = 14.sp,
                                color = grayColor
                            )
                        )
                    }
                    Spacer(modifier = GlanceModifier.width(8.dp))
                    Column(modifier = GlanceModifier.defaultWeight()) {
                        Text(
                            text = data.examMode + data.examTitle,
                            style = TextStyle(
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Medium
                            )
                        )
                        Text(
                            text = "研途",
                            style = TextStyle(
                                fontSize = 11.sp,
                                color = grayColor
                            )
                        )
                    }
                }

                Spacer(modifier = GlanceModifier.height(8.dp))

                // 底部：统计数据
                Row(
                    modifier = GlanceModifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // 任务
                    StatItem(
                        label = "任务",
                        value = "${data.taskCompleted}/${data.taskTotal}",
                        accentColor = accentColor,
                        grayColor = grayColor,
                        modifier = GlanceModifier.defaultWeight()
                    )
                    // 番茄钟
                    StatItem(
                        label = "番茄钟",
                        value = "${data.pomodoroCount}",
                        accentColor = accentColor,
                        grayColor = grayColor,
                        modifier = GlanceModifier.defaultWeight()
                    )
                    // 打卡
                    StatItem(
                        label = "打卡",
                        value = if (data.isCheckedIn) "✓" else "—",
                        accentColor = accentColor,
                        grayColor = grayColor,
                        modifier = GlanceModifier.defaultWeight()
                    )
                }
            }
        }
    }

    @Composable
    private fun StatItem(
        label: String,
        value: String,
        accentColor: ColorProvider,
        grayColor: ColorProvider,
        modifier: GlanceModifier = GlanceModifier
    ) {
        Column(
            modifier = modifier,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = value,
                style = TextStyle(
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = accentColor
                )
            )
            Text(
                text = label,
                style = TextStyle(
                    fontSize = 11.sp,
                    color = grayColor
                )
            )
        }
    }
}
