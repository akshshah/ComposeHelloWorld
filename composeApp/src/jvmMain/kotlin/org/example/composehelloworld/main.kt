package org.example.composehelloworld

import androidx.compose.runtime.remember
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import io.ktor.client.engine.okhttp.OkHttp
import org.example.composehelloworld.di.initKoin
import org.example.composehelloworld.networking.InsultSensorClient
import org.example.composehelloworld.networking.createHttpClient

fun main() {
    initKoin()
    val prefs = createDataStore {
        DATA_STORE_FILE_NAME
    }
    application {
        Window(
            onCloseRequest = ::exitApplication,
            title = "ComposeHelloWorld",
        ) {
            App(
                batteryManager = remember { BatteryManager() },
                client = remember { InsultSensorClient(createHttpClient(OkHttp.create())) },
                prefs = remember { prefs }
            )
        }
    }
}