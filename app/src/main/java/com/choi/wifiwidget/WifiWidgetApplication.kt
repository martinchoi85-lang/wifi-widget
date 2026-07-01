package com.choi.wifiwidget

import android.app.Application
import android.content.Intent
import android.os.Build
import com.choi.wifiwidget.data.NetworkStatusRepository
import com.choi.wifiwidget.service.NetworkMonitorService
import com.choi.wifiwidget.util.AppLogger

class WifiWidgetApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        AppLogger.d("WifiWidgetApplication onCreate")
        NetworkStatusRepository.init(this)
        
        try {
            val intent = Intent(this, NetworkMonitorService::class.java)
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                startForegroundService(intent)
            } else {
                startService(intent)
            }
        } catch (e: Exception) {
            AppLogger.e("Failed to start NetworkMonitorService from Application (background restriction)", e)
        }
    }
}
