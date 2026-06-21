package com.choi.wifiwidget.widget

import android.content.Context
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetReceiver
import com.choi.wifiwidget.util.AppLogger

class ParentSafetyWidget1x1Receiver : GlanceAppWidgetReceiver() {
    override val glanceAppWidget: GlanceAppWidget = ParentSafetyWidget1x1()

    override fun onEnabled(context: Context) {
        super.onEnabled(context)
        AppLogger.d("ParentSafetyWidget1x1 Enabled")
    }

    override fun onDisabled(context: Context) {
        super.onDisabled(context)
        AppLogger.d("ParentSafetyWidget1x1 Disabled")
    }
}
