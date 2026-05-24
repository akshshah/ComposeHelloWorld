package org.example.composehelloworld

import androidx.compose.runtime.remember
import androidx.compose.ui.window.ComposeUIViewController
import io.ktor.client.engine.darwin.Darwin
import org.example.composehelloworld.di.initKoin
import org.example.composehelloworld.networking.InsultSensorClient
import org.example.composehelloworld.networking.createHttpClient

fun MainViewController() = ComposeUIViewController(
    configure = {
        initKoin()
    }
) {
    App(
        batteryManager = remember { BatteryManager() },
        client = remember { InsultSensorClient(createHttpClient(Darwin.create())) },
        prefs = remember { createDataStore() }
    )
}