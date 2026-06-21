package com.choi.wifiwidget.widget

import android.content.Context
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetReceiver
import com.choi.wifiwidget.util.AppLogger

class ParentSafetyWidget2x2Receiver : GlanceAppWidgetReceiver() {
    override val glanceAppWidget: GlanceAppWidget = ParentSafetyWidget2x2()

    override fun onEnabled(context: Context) {
        super.onEnabled(context)
        AppLogger.d("ParentSafetyWidget2x2 Enabled")
    }

    override fun onDisabled(context: Context) {
        super.onDisabled(context)
        AppLogger.d("ParentSafetyWidget2x2 Disabled")
    }
}
