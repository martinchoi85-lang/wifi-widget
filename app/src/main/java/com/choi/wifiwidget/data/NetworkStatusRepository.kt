package com.choi.wifiwidget.data

import android.content.Context
import android.net.ConnectivityManager
import android.net.Network
import android.net.NetworkCapabilities
import androidx.annotation.RequiresPermission
import com.choi.wifiwidget.model.WidgetUiState
import com.choi.wifiwidget.util.AppLogger
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow

class NetworkStatusRepository(context: Context) {

    private val connectivityManager =
        context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager

    @RequiresPermission(android.Manifest.permission.ACCESS_NETWORK_STATE)
    fun observeNetworkStatus(): Flow<WidgetUiState> = callbackFlow {
        val callback = object : ConnectivityManager.NetworkCallback() {
            override fun onAvailable(network: Network) {
                val capabilities = connectivityManager.getNetworkCapabilities(network)
                val state = if (capabilities?.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) == true) {
                    WidgetUiState.SAFE
                } else {
                    WidgetUiState.WARNING
                }
                AppLogger.d("Network onAvailable", data = state)
                trySend(state)
            }

            override fun onLost(network: Network) {
                AppLogger.d("Network onLost", data = WidgetUiState.WARNING)
                trySend(WidgetUiState.WARNING)
            }

            override fun onCapabilitiesChanged(
                network: Network,
                networkCapabilities: NetworkCapabilities
            ) {
                super.onCapabilitiesChanged(network, networkCapabilities)
                val state = if (networkCapabilities.hasTransport(NetworkCapabilities.TRANSPORT_WIFI)) {
                    WidgetUiState.SAFE
                } else {
                    WidgetUiState.WARNING
                }
                AppLogger.d("Network onCapabilitiesChanged", data = state)
                trySend(state)
            }
        }

        AppLogger.d("Registering DefaultNetworkCallback")
        connectivityManager.registerDefaultNetworkCallback(callback)

        val activeNetwork = connectivityManager.activeNetwork
        val capabilities = connectivityManager.getNetworkCapabilities(activeNetwork)
        val initialState = if (capabilities?.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) == true) {
            WidgetUiState.SAFE
        } else {
            WidgetUiState.WARNING
        }
        AppLogger.d("Initial Network Status", data = initialState)
        trySend(initialState)

        awaitClose {
            AppLogger.d("Unregistering NetworkCallback")
            connectivityManager.unregisterNetworkCallback(callback)
        }
    }
}
