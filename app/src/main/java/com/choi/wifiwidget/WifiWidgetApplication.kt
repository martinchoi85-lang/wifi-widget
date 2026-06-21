package com.choi.wifiwidget

import android.app.Application
import com.choi.wifiwidget.data.NetworkStatusRepository
import com.choi.wifiwidget.util.AppLogger

class WifiWidgetApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        AppLogger.d("WifiWidgetApplication onCreate")
        NetworkStatusRepository.init(this)
    }
}
