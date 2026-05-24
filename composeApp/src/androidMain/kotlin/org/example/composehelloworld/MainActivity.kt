package org.example.composehelloworld

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.remember
import io.ktor.client.engine.okhttp.OkHttp
import org.example.composehelloworld.networking.InsultSensorClient
import org.example.composehelloworld.networking.createHttpClient

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        setContent {
            App(
                batteryManager = remember { BatteryManager(applicationContext) },
                client = remember { InsultSensorClient(createHttpClient(OkHttp.create())) },
                prefs = remember { createDataStore(context = applicationContext) }
            )
        }
    }
}