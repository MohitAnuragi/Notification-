package com.example.notificationincompose


import android.Manifest
import androidx.annotation.RequiresPermission
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val notificationBuilder: NotificationCompat.Builder, // A tool to build/design notifications
    private val notificationManager: NotificationManagerCompat  // A tool to send/show notifications
) : ViewModel() {

    @RequiresPermission(Manifest.permission.POST_NOTIFICATIONS)
    fun showSimpleNotification() {
        notificationManager.notify(1, notificationBuilder.build())
    }

    @RequiresPermission(Manifest.permission.POST_NOTIFICATIONS)
    fun updateSimpleNotification() {
        notificationManager.notify(1, notificationBuilder
            .setContentTitle("Updated Notification")
            .build()
        )
    }
    fun cancelSimpleNotification() {
        notificationManager.cancel(1)
    }

}




//@RequiresPermission(Manifest.permission.POST_NOTIFICATIONS)
//fun showSimpleNotification() {
//    val notification = notificationBuilder
//        .setContentTitle("Welcome") // Explicitly set initial title
//        .setContentText("YouTube Channel: Stevdza-San")
//        .build()
//    notificationManager.notify(1, notification)
//}
//
//    @RequiresPermission(Manifest.permission.POST_NOTIFICATIONS)
//    fun updateSimpleNotification() {
//        val updatedNotification = notificationBuilder
//            .setContentTitle("NEW TITLE")
//            .setContentText("Updated notification content")
//            .build()
//        notificationManager.notify(1, updatedNotification)
//    }