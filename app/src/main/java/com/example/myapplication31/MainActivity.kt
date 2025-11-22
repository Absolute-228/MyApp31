package com.example.myapplication31

import android.Manifest
import android.app.Notification
import android.content.pm.PackageManager
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.example.myapplication31.ui.theme.MyApplication31Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        NotificationHelper.onCreateNotificationChannels(this)
        enableEdgeToEdge()
        setContent {
            MyApplication31Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    NotificationScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun NotificationScreen(modifier: Modifier) {
    val context = LocalContext.current

    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) {
            NotificationHelper.showSimpleNotification(context)
        }
    }

    Box(modifier = modifier) {
        Column { Button(onClick = {

            if (ContextCompat.checkSelfPermission(
                    context,
                    Manifest.permission.POST_NOTIFICATIONS
                ) == PackageManager.PERMISSION_GRANTED
            ) {
                NotificationHelper.showSimpleNotification(context)

            } else {
                permissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
            }

        }) {
            Text("Показать уведомление")
        }

            Spacer(modifier = Modifier.height(20.dp))
            Button(onClick = {

                if (ContextCompat.checkSelfPermission(
                        context,
                        Manifest.permission.POST_NOTIFICATIONS
                    ) == PackageManager.PERMISSION_GRANTED
                ) {
                    NotificationHelper.showImportantNotification(context)

                } else {
                    permissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                }

            }) {
                Text("Важное уведомление")
            }

            Spacer(modifier = Modifier.height(20.dp))

            Button(onClick = {

                if (ContextCompat.checkSelfPermission(
                        context,
                        Manifest.permission.POST_NOTIFICATIONS
                    ) == PackageManager.PERMISSION_GRANTED
                ) {
                    NotificationHelper.showSilentNotification(context)

                } else {
                    permissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                }

            }) {
                Text("Тихое уведомление")
            }

            Spacer(modifier = Modifier.height(20.dp))

            Button(onClick = {
                if (ContextCompat.checkSelfPermission(
                        context,
                        Manifest.permission.POST_NOTIFICATIONS
                    ) == PackageManager.PERMISSION_GRANTED
                ){
                    NotificationHelper.showNotificationWithIntent((context))}
                else{permissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)}
            }
            ) {Text("Уведомление открыть приложение") }

            Spacer(modifier = Modifier.height(20.dp))
            Button(onClick = {
                if (ContextCompat.checkSelfPermission(
                        context,
                        Manifest.permission.POST_NOTIFICATIONS
                    ) == PackageManager.PERMISSION_GRANTED
                ){
                    NotificationHelper.showNotificationWithCommand((context))}
                else{permissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)}
            }
            ) {Text("Уведомление отправить команду") }

            Spacer(modifier = Modifier.height(20.dp))
            Button(onClick = {
                if (ContextCompat.checkSelfPermission(
                        context,
                        Manifest.permission.POST_NOTIFICATIONS
                    ) == PackageManager.PERMISSION_GRANTED
                ){
                    NotificationHelper.showBlockScreenNotification((context))
                NotificationHelper.showNotificationRusol((context))}
                else{permissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)}
            }
            ) {Text("Уведомление на экран блокировки") }
        } }


}
