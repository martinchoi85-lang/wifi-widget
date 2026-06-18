package com.choi.wifiwidget.widget

import android.content.Context
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetReceiver
import androidx.glance.appwidget.updateAll
import com.choi.wifiwidget.data.NetworkStatusRepository
import com.choi.wifiwidget.util.AppLogger
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class ParentSafetyWidgetReceiver : GlanceAppWidgetReceiver() {
    override val glanceAppWidget: GlanceAppWidget = ParentSafetyWidget()

    private val coroutineScope = CoroutineScope(Dispatchers.IO)

    override fun onEnabled(context: Context) {
        super.onEnabled(context)
        AppLogger.d("Widget Enabled")
        startObservingNetwork(context)
    }

    override fun onUpdate(context: Context, appWidgetManager: android.appwidget.AppWidgetManager, appWidgetIds: IntArray) {
        super.onUpdate(context, appWidgetManager, appWidgetIds)
        startObservingNetwork(context)
    }

    private fun startObservingNetwork(context: Context) {
        coroutineScope.launch {
            NetworkStatusRepository(context.applicationContext).observeNetworkStatus().collect { state ->
                AppLogger.d("Network state changed, triggering updateAll", data = state)
                ParentSafetyWidget.currentState = state
                ParentSafetyWidget().updateAll(context.applicationContext)
            }
        }
    }

    override fun onDisabled(context: Context) {
        super.onDisabled(context)
        AppLogger.d("Widget Disabled")
    }
}
