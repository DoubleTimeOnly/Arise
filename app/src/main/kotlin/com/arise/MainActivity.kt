package com.arise

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.arise.alarm.AlarmService
import com.arise.ui.theme.AriseTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AriseTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    HomeScreen()
                }
            }
        }
    }
}

@Composable
fun HomeScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Arise - Task Gated Alarm", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(32.dp))

        Button(onClick = {
            // Schedule alarm for 1 minute in future
            AlarmService.scheduleAlarm(com.arise.App.instance, delayMinutes = 1)
        }) {
            Text("Set Alarm (1 min)")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {
            AlarmService.cancelAlarm(com.arise.App.instance)
        }) {
            Text("Cancel Alarm")
        }

        Spacer(modifier = Modifier.height(32.dp))
        Text("Tap 'Set Alarm' to schedule an alarm for 1 minute from now.", style = MaterialTheme.typography.bodySmall)
    }
}
