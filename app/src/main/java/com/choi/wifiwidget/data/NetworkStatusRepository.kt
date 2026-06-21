package com.choi.wifiwidget.data

import android.content.Context
import android.net.ConnectivityManager
import android.net.Network
import android.net.NetworkCapabilities
import androidx.glance.appwidget.updateAll
import androidx.work.CoroutineWorker
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.WorkerParameters
import com.choi.wifiwidget.model.WidgetUiState
import com.choi.wifiwidget.util.AppLogger
import com.choi.wifiwidget.widget.ParentCoinWidget
import com.choi.wifiwidget.widget.ParentSafetyWidget1x1
import com.choi.wifiwidget.widget.ParentSafetyWidget2x2
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.util.concurrent.TimeUnit

object NetworkStatusRepository {

    @Volatile
    private var initialized = false

    fun init(context: Context) {
        if (initialized) return
        synchronized(this) {
            if (initialized) return
            val appContext = context.applicationContext
            val cm = appContext.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager

            cm.registerDefaultNetworkCallback(object : ConnectivityManager.NetworkCallback() {
                override fun onAvailable(network: Network) {
                    AppLogger.d("NetworkCallback onAvailable")
                    updateAllWidgets(appContext)
                }

                override fun onLost(network: Network) {
                    AppLogger.d("NetworkCallback onLost")
                    updateAllWidgets(appContext)
                }

                override fun onCapabilitiesChanged(
                    network: Network,
                    networkCapabilities: NetworkCapabilities
                ) {
                    AppLogger.d("NetworkCallback onCapabilitiesChanged")
                    updateAllWidgets(appContext)
                }
            })
            initialized = true
            AppLogger.d("registerDefaultNetworkCallback registered")

            enqueuePeriodicCheck(appContext)
        }
    }

    fun getCurrentUiState(context: Context): WidgetUiState {
        val cm = context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
        val caps = cm.getNetworkCapabilities(cm.activeNetwork)
        val isWifi = caps?.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) == true
        val isValidated = caps?.hasCapability(NetworkCapabilities.NET_CAPABILITY_VALIDATED) == true
        val state = if (isWifi && isValidated) WidgetUiState.SAFE else WidgetUiState.WARNING
        AppLogger.d("getCurrentUiState", data = state)
        return state
    }

    private var updateJob: kotlinx.coroutines.Job? = null
    private val scope = CoroutineScope(Dispatchers.IO)

    private fun updateAllWidgets(context: Context) {
        updateJob?.cancel()
        updateJob = scope.launch {
            kotlinx.coroutines.delay(500) // 500ms 디바운스
            try {
                ParentSafetyWidget1x1().updateAll(context)
                ParentSafetyWidget2x2().updateAll(context)
                ParentCoinWidget().updateAll(context)
                AppLogger.d("updateAllWidgets completed")
            } catch (e: Exception) {
                AppLogger.e("updateAllWidgets failed", e)
            }
        }
    }

    private fun enqueuePeriodicCheck(context: Context) {
        val request = PeriodicWorkRequestBuilder<WidgetUpdateWorker>(15, TimeUnit.MINUTES).build()
        WorkManager.getInstance(context).enqueueUniquePeriodicWork(
            "widget_periodic_update",
            ExistingPeriodicWorkPolicy.KEEP,
            request
        )
        AppLogger.d("PeriodicWork enqueued (15 min)")
    }

    class WidgetUpdateWorker(
        private val context: Context,
        params: WorkerParameters
    ) : CoroutineWorker(context, params) {
        override suspend fun doWork(): androidx.work.ListenableWorker.Result {
            AppLogger.d("WidgetUpdateWorker doWork")
            init(context)
            ParentSafetyWidget1x1().updateAll(context)
            ParentSafetyWidget2x2().updateAll(context)
            ParentCoinWidget().updateAll(context)
            return androidx.work.ListenableWorker.Result.success()
        }
    }
}
