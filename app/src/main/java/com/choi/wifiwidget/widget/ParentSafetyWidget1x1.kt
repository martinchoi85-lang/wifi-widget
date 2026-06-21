package com.choi.wifiwidget.widget

import android.content.Context
import androidx.compose.ui.unit.dp
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.Image
import androidx.glance.ImageProvider
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.provideContent
import androidx.glance.background
import androidx.glance.layout.Alignment
import androidx.glance.layout.Box
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.size
import com.choi.wifiwidget.R
import com.choi.wifiwidget.model.WidgetUiState
import com.choi.wifiwidget.util.AppLogger

class ParentSafetyWidget1x1 : GlanceAppWidget() {

    override suspend fun provideGlance(context: Context, id: GlanceId) {
        com.choi.wifiwidget.data.NetworkStatusRepository.init(context)
        val currentState = com.choi.wifiwidget.data.NetworkStatusRepository.getCurrentUiState(context)
        AppLogger.d("ParentSafetyWidget1x1 provideGlance called", data = currentState)

        provideContent {
            val bgDrawable = if (currentState == WidgetUiState.SAFE) {
                R.drawable.bg_rounded_rect_safe
            } else {
                R.drawable.bg_rounded_rect_warning
            }

            Box(
                modifier = GlanceModifier
                    .fillMaxSize()
                    .background(ImageProvider(bgDrawable)),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    provider = ImageProvider(R.drawable.ic_wifi),
                    contentDescription = "Wi-Fi Status",
                    modifier = GlanceModifier.size(32.dp)
                )
            }
        }
    }
}
