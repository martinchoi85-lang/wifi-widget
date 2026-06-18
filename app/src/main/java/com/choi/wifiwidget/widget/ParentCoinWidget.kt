package com.choi.wifiwidget.widget

import android.content.Context
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.ImageProvider
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.provideContent
import androidx.glance.background
import androidx.glance.layout.Alignment
import androidx.glance.layout.Box
import androidx.glance.layout.Column
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.padding
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import androidx.glance.color.ColorProvider
import com.choi.wifiwidget.R
import com.choi.wifiwidget.model.WidgetUiState
import com.choi.wifiwidget.util.AppLogger

class ParentCoinWidget : GlanceAppWidget() {
    companion object {
        var currentState: WidgetUiState = WidgetUiState.SAFE
    }

    override suspend fun provideGlance(context: Context, id: GlanceId) {
        AppLogger.d("ParentCoinWidget provideGlance called", data = currentState)

        provideContent {
            val bgDrawable = if (currentState == WidgetUiState.SAFE) R.drawable.bg_coin_safe else R.drawable.bg_coin_warning
            val iconText = if (currentState == WidgetUiState.SAFE) "✓" else "!"
            val descText = if (currentState == WidgetUiState.SAFE) "무료" else "유료"

            Box(
                modifier = GlanceModifier
                    .fillMaxSize()
                    .background(ImageProvider(bgDrawable)),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = iconText,
                        style = TextStyle(
                            color = ColorProvider(day = Color.White, night = Color.White),
                            fontSize = 32.sp,
                            fontWeight = FontWeight.Bold
                        )
                    )
                    Text(
                        text = descText,
                        style = TextStyle(
                            color = ColorProvider(day = Color.White, night = Color.White),
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        ),
                        modifier = GlanceModifier.padding(top = 2.dp)
                    )
                }
            }
        }
    }
}
