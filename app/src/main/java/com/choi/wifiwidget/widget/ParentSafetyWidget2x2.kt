package com.choi.wifiwidget.widget

import android.content.Context
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.Image
import androidx.glance.ImageProvider
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.provideContent
import androidx.glance.background
import androidx.glance.layout.Alignment
import androidx.glance.layout.Box
import androidx.glance.layout.Column
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.padding
import androidx.glance.layout.size
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import androidx.glance.color.ColorProvider
import com.choi.wifiwidget.R
import com.choi.wifiwidget.model.WidgetUiState
import com.choi.wifiwidget.util.AppLogger

class ParentSafetyWidget2x2 : GlanceAppWidget() {

    override suspend fun provideGlance(context: Context, id: GlanceId) {
        com.choi.wifiwidget.data.NetworkStatusRepository.init(context)
        val currentState = com.choi.wifiwidget.data.NetworkStatusRepository.getCurrentUiState(context)
        AppLogger.d("ParentSafetyWidget2x2 provideGlance called", data = currentState)

        provideContent {
            val bgDrawable = if (currentState == WidgetUiState.SAFE) {
                R.drawable.bg_rounded_rect_safe
            } else {
                R.drawable.bg_rounded_rect_warning
            }

            val textValue = if (currentState == WidgetUiState.SAFE) "무료 인터넷" else "유료 인터넷"

            Box(
                modifier = GlanceModifier
                    .fillMaxSize()
                    .background(ImageProvider(bgDrawable)),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Image(
                        provider = ImageProvider(R.drawable.ic_wifi),
                        contentDescription = "Wi-Fi Status",
                        modifier = GlanceModifier.size(48.dp)
                    )
                    Text(
                        text = textValue,
                        style = TextStyle(
                            color = ColorProvider(day = Color.White, night = Color.White),
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        ),
                        modifier = GlanceModifier.padding(top = 8.dp)
                    )
                }
            }
        }
    }
}
