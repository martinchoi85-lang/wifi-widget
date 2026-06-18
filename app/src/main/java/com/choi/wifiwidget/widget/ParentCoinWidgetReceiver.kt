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

class ParentCoinWidgetReceiver : GlanceAppWidgetReceiver() {
    override val glanceAppWidget: GlanceAppWidget = ParentCoinWidget()

    private val coroutineScope = CoroutineScope(Dispatchers.IO)

    override fun onEnabled(context: Context) {
        super.onEnabled(context)
        AppLogger.d("ParentCoinWidget Enabled")
        startObservingNetwork(context)
    }

    override fun onUpdate(context: Context, appWidgetManager: android.appwidget.AppWidgetManager, appWidgetIds: IntArray) {
        super.onUpdate(context, appWidgetManager, appWidgetIds)
        startObservingNetwork(context)
    }

    private fun startObservingNetwork(context: Context) {
        coroutineScope.launch {
            NetworkStatusRepository(context.applicationContext).observeNetworkStatus().collect { state ->
                AppLogger.d("Network state changed (Coin), triggering updateAll", data = state)
                ParentCoinWidget.currentState = state
                ParentCoinWidget().updateAll(context.applicationContext)
            }
        }
    }

    override fun onDisabled(context: Context) {
        super.onDisabled(context)
        AppLogger.d("ParentCoinWidget Disabled")
    }
}
