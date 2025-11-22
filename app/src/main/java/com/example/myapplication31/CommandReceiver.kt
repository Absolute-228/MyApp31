package com.example.myapplication31

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.widget.Toast

class CommandReceiver : BroadcastReceiver(){
    override fun onReceive(context: Context?, intent: Intent?) {
        val command = intent?.getStringExtra("command")
        Toast.makeText(context, "Команда получена $command", Toast.LENGTH_SHORT).show()
    }
}