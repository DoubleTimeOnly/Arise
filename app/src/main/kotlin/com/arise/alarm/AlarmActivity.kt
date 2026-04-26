package com.arise.alarm

import android.media.RingtoneManager
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.arise.ui.theme.AriseTheme

class AlarmActivity : ComponentActivity() {

    private var alarmTone: android.media.Ringtone? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Keep screen on and show over lock screen
        window.addFlags(
            android.view.WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON or
            android.view.WindowManager.LayoutParams.FLAG_SHOW_WHEN_LOCKED or
            android.view.WindowManager.LayoutParams.FLAG_TURN_SCREEN_ON or
            android.view.WindowManager.LayoutParams.FLAG_DISMISS_KEYGUARD
        )

        // Start alarm sound
        playAlarmSound()

        setContent {
            AriseTheme {
                Surface(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(MaterialTheme.colorScheme.background)
                ) {
                    AlarmScreen(onDismiss = { dismissAlarm() })
                }
            }
        }
    }

    private fun playAlarmSound() {
        val ringtoneUri = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_ALARM)
        alarmTone = RingtoneManager.getRingtone(this, ringtoneUri)
        alarmTone?.play()
    }

    private fun stopAlarmSound() {
        alarmTone?.stop()
    }

    private fun dismissAlarm() {
        stopAlarmSound()
        finish()
    }

    override fun onDestroy() {
        super.onDestroy()
        stopAlarmSound()
    }

    override fun onBackPressed() {
        // Override back button to prevent dismissal
        // Do nothing - user must complete tasks to dismiss
    }
}

@Composable
fun AlarmScreen(onDismiss: () -> Unit) {
    val cardIndex = remember { mutableIntStateOf(0) }
    val cardFlipped = remember { mutableIntStateOf(0) }
    val completedCards = remember { mutableIntStateOf(0) }

    val mockCards = listOf(
        MockFlashcard("What is the capital of France?", "Paris"),
        MockFlashcard("What is 2 + 2?", "4"),
        MockFlashcard("What is the largest planet?", "Jupiter"),
        MockFlashcard("What is the speed of light?", "299,792,458 m/s"),
        MockFlashcard("What is the symbol for gold?", "Au")
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF1a1a1a))
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        // Header
        Text(
            "Wake Up!",
            style = MaterialTheme.typography.headlineLarge,
            color = Color.White,
            modifier = Modifier.padding(top = 32.dp)
        )

        Text(
            "Review ${completedCards.value} / ${mockCards.size} flashcards",
            style = MaterialTheme.typography.bodyMedium,
            color = Color.Gray
        )

        // Flashcard
        if (completedCards.value < mockCards.size) {
            val currentCard = mockCards[cardIndex.value]
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(300.dp)
                    .background(Color(0xFF2d2d2d))
                    .clickable {
                        cardFlipped.value = if (cardFlipped.value == 0) 1 else 0
                    }
                    .padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    if (cardFlipped.value == 0) currentCard.front else currentCard.back,
                    style = MaterialTheme.typography.headlineSmall.copy(fontSize = 20.sp),
                    color = Color.White,
                    modifier = Modifier.padding(16.dp)
                )
            }

            Text(
                "Tap to reveal answer",
                style = MaterialTheme.typography.bodySmall,
                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Next button
            Button(
                onClick = {
                    cardFlipped.value = 0
                    completedCards.value++
                    if (cardIndex.value < mockCards.size - 1) {
                        cardIndex.value++
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
            ) {
                Text("Next Card", fontSize = 18.sp)
            }
        } else {
            // All cards completed
            Text(
                "All done! 🎉",
                style = MaterialTheme.typography.headlineMedium,
                color = Color.White
            )

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = onDismiss,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
            ) {
                Text("Dismiss Alarm", fontSize = 18.sp)
            }
        }

        Spacer(modifier = Modifier.height(32.dp))
    }
}

data class MockFlashcard(val front: String, val back: String)
