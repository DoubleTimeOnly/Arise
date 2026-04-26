package com.arise.alarm

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log

class AlarmReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context?, intent: Intent?) {
        Log.d("AlarmReceiver", "Alarm triggered!")

        if (context != null) {
            val alarmIntent = Intent(context, AlarmActivity::class.java).apply {
                action = "com.arise.alarm.ALARM"
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            }
            context.startActivity(alarmIntent)
        }
    }
}

class BootCompletedReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context?, intent: Intent?) {
        Log.d("BootCompletedReceiver", "Device booted. Rescheduling alarms...")
        // TODO: Reschedule persistent alarms from database
    }
}
