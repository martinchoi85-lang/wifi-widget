package com.choi.wifiwidget.data

import android.content.Context
import android.net.ConnectivityManager
import android.net.Network
import android.net.NetworkCapabilities
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.glance.appwidget.GlanceAppWidgetManager
import androidx.glance.appwidget.state.updateAppWidgetState
import com.choi.wifiwidget.model.WidgetUiState
import com.choi.wifiwidget.util.AppLogger
import com.choi.wifiwidget.widget.ParentCoinWidget
import com.choi.wifiwidget.widget.ParentSafetyWidget1x1
import com.choi.wifiwidget.widget.ParentSafetyWidget2x2
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

object NetworkStatusRepository {

    val WIFI_STATE_KEY = stringPreferencesKey("wifi_state")

    @Volatile
    private var initialized = false

    private val scope = CoroutineScope(Dispatchers.IO)

    fun init(context: Context) {
        if (initialized) return
        synchronized(this) {
            if (initialized) return
            val appContext = context.applicationContext
            val cm = appContext.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager

            cm.registerDefaultNetworkCallback(object : ConnectivityManager.NetworkCallback() {
                override fun onAvailable(network: Network) {
                    AppLogger.d("NetworkCallback onAvailable")
                    onNetworkChanged(appContext)
                }

                override fun onLost(network: Network) {
                    AppLogger.d("NetworkCallback onLost")
                    onNetworkChanged(appContext)
                }

                override fun onCapabilitiesChanged(
                    network: Network,
                    networkCapabilities: NetworkCapabilities
                ) {
                    AppLogger.d("NetworkCallback onCapabilitiesChanged")
                    onNetworkChanged(appContext)
                }
            })
            initialized = true
            AppLogger.d("registerDefaultNetworkCallback registered")
        }
    }

    fun evaluateCurrentState(context: Context): WidgetUiState {
        val cm = context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
        val caps = cm.getNetworkCapabilities(cm.activeNetwork)
        val isWifi = caps?.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) == true
        val isValidated = caps?.hasCapability(NetworkCapabilities.NET_CAPABILITY_VALIDATED) == true
        val state = if (isWifi && isValidated) WidgetUiState.SAFE else WidgetUiState.WARNING
        AppLogger.d("evaluateCurrentState", data = state)
        return state
    }

    /**
     * NetworkCallback에서 호출. ConnectivityManager에서 현재 상태를 평가한 뒤,
     * Glance Preferences에 직접 기록(Write)하고 각 위젯의 update()를 트리거한다.
     * 이렇게 해야 Glance가 상태 변경을 인지하고 provideGlance를 재실행한다.
     */
    private fun onNetworkChanged(context: Context) {
        scope.launch {
            val state = evaluateCurrentState(context)
            val stateValue = state.name
            AppLogger.d("onNetworkChanged pushing state to Glance Preferences", data = stateValue)

            pushStateToWidgets(context, ParentSafetyWidget1x1(), stateValue)
            pushStateToWidgets(context, ParentSafetyWidget2x2(), stateValue)
            pushStateToWidgets(context, ParentCoinWidget(), stateValue)

            AppLogger.d("onNetworkChanged all widgets updated")
        }
    }

    private suspend fun pushStateToWidgets(
        context: Context,
        widget: androidx.glance.appwidget.GlanceAppWidget,
        stateValue: String
    ) {
        try {
            val glanceIds = GlanceAppWidgetManager(context).getGlanceIds(widget.javaClass)
            AppLogger.d("pushStateToWidgets ${widget.javaClass.simpleName}", data = "ids=${glanceIds.size}")
            for (glanceId in glanceIds) {
                updateAppWidgetState(context, glanceId) { prefs ->
                    prefs[WIFI_STATE_KEY] = stateValue
                }
                widget.update(context, glanceId)
            }
        } catch (e: Exception) {
            AppLogger.e("pushStateToWidgets failed for ${widget.javaClass.simpleName}", error = e)
        }
    }
}
