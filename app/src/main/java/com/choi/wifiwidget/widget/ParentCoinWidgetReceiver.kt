package com.choi.wifiwidget.widget

import android.content.Context
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetReceiver
import com.choi.wifiwidget.util.AppLogger

class ParentCoinWidgetReceiver : GlanceAppWidgetReceiver() {
    override val glanceAppWidget: GlanceAppWidget = ParentCoinWidget()

    override fun onEnabled(context: Context) {
        super.onEnabled(context)
        AppLogger.d("ParentCoinWidget Enabled")
    }

    override fun onDisabled(context: Context) {
        super.onDisabled(context)
        AppLogger.d("ParentCoinWidget Disabled")
    }
}
