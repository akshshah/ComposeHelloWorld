package org.example.composehelloworld

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import composehelloworld.composeapp.generated.resources.Res
import composehelloworld.composeapp.generated.resources.battery_level_string
import composehelloworld.composeapp.generated.resources.sailboat_svgrepo_com
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import kotlinx.serialization.Serializable
import org.example.composehelloworld.dependencies.MyViewModel
import org.example.composehelloworld.networking.InsultSensorClient
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel
import util.NetworkError
import util.onError
import util.onSuccess


@Serializable
object HomeRoute

@Composable
@Preview
fun App(
    batteryManager: BatteryManager,
    client: InsultSensorClient,
    prefs: DataStore<Preferences>
) {
    MaterialTheme {
        var censoredText by remember {
            mutableStateOf<String?>(null)
        }
        var uncensoredText by remember {
            mutableStateOf("")
        }
        var isLoading by remember {
            mutableStateOf(false)
        }
        var errorMessage by remember {
            mutableStateOf<NetworkError?>(null)
        }
        val counter by prefs
            .data
            .map { preferences ->
                val counterKey = intPreferencesKey("counter")
                preferences[counterKey] ?: 0
            }
            .collectAsState(0)
        val scope = rememberCoroutineScope()

        NavHost(
            navController = rememberNavController(),
            startDestination = HomeRoute
        ) {
            composable<HomeRoute>{
                val viewModel = koinViewModel<MyViewModel>()
                Column(
                    modifier = Modifier.fillMaxSize().padding(horizontal = 20.dp),
                    verticalArrangement = Arrangement.Center
                ){
                    Text(
                        text = "Example - Using resources in CMP",
                        fontWeight = FontWeight.Bold
                    )
                    Image(
                        painterResource(Res.drawable.sailboat_svgrepo_com), null
                    )
                    Spacer(modifier = Modifier.height(20.dp))
                    Text(
                        text = "Example - Expect & native system in CMP",
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "${stringResource(Res.string.battery_level_string)} ${batteryManager.getBatteryLevel()}"
                    )
                    Spacer(modifier = Modifier.height(20.dp))
                    Text(
                        text = "Example - Dependency Injection in CMP",
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = viewModel.getHelloWorldString()
                    )
                    Spacer(modifier = Modifier.height(20.dp))
                    Text(
                        text = "Example - API call using KTOR in CMP",
                        fontWeight = FontWeight.Bold
                    )
                    TextField(
                        value = uncensoredText,
                        onValueChange = { uncensoredText = it},
                        modifier = Modifier.padding(16.dp).fillMaxWidth(),
                        placeholder = {
                            Text("Uncensored text")
                        }
                    )
                    Button(
                        modifier = Modifier.align(Alignment.CenterHorizontally),
                        onClick = {
                        scope.launch {
                            isLoading = true
                            errorMessage = null

                            client.censorWords(uncensoredText)
                                .onSuccess {
                                    censoredText = it
                                }
                                .onError {
                                    errorMessage = it
                                }
                            isLoading = false
                        }
                    }){
                        if(isLoading){
                            CircularProgressIndicator(
                                modifier = Modifier.size(15.dp),
                                strokeWidth = 1.dp,
                                color = Color.White
                            )
                        } else {
                            Text("Censor!")
                        }
                    }
                    censoredText?.let {
                        Text(it)
                    }
                    errorMessage?.let {
                        Text(it.name, color = Color.Red)
                    }
                    Spacer(modifier = Modifier.height(20.dp))
                    Text(
                        text = "Example - Datastore Preferences in CMP",
                        fontWeight = FontWeight.Bold
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceAround,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = counter.toString(),
                            fontSize = 24.sp
                        )
                        Button(
                            onClick = {
                                scope.launch { prefs.edit { dataStore ->
                                    val counterKey = intPreferencesKey("counter")
                                    dataStore[counterKey] = counter + 1
                                }}
                            }
                        ){
                            Text(
                                text = "Increment & Save"
                            )
                        }
                    }
                }
            }
        }
    }
}