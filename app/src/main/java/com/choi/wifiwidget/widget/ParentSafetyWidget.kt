package com.choi.wifiwidget.widget

import android.content.Context
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.sp
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.provideContent
import androidx.glance.background
import androidx.glance.layout.Alignment
import androidx.glance.layout.Box
import androidx.glance.layout.fillMaxSize
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import com.choi.wifiwidget.model.WidgetUiState
import com.choi.wifiwidget.util.AppLogger
import androidx.glance.color.ColorProvider

class ParentSafetyWidget : GlanceAppWidget() {

    companion object {
        var currentState: WidgetUiState = WidgetUiState.SAFE
    }

    override suspend fun provideGlance(context: Context, id: GlanceId) {
        AppLogger.d("provideGlance called", data = currentState)

        provideContent {
            val bgColor = if (currentState == WidgetUiState.SAFE) Color(0xFF4CAF50) else Color(0xFFF44336)
            val textValue = if (currentState == WidgetUiState.SAFE) "와이파이 안심 연결\n(인터넷 무료 이용 중)" else "데이터 요금 주의!\n(유료 데이터 사용 중)"

            Box(
                modifier = GlanceModifier
                    .fillMaxSize()
                    .background(bgColor),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = textValue,
                    style = TextStyle(
                        color = ColorProvider(day = Color.White, night = Color.White),
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )
                )
            }
        }
    }
}
