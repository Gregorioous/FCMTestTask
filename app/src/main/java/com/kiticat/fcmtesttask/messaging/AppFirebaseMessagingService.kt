package com.kiticat.fcmtesttask.messaging

import android.util.Log
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.Data
import androidx.work.WorkManager
import com.kiticat.fcmtesttask.worker.MessageWorker

class AppFirebaseMessagingService : FirebaseMessagingService() {

    override fun onMessageReceived(remoteMessage: RemoteMessage) {

        Log.d("FCMService", "From: ${remoteMessage.from}")

        val title = remoteMessage.notification?.title ?: remoteMessage.data["title"]

        val body = remoteMessage.notification?.body ?: remoteMessage.data["body"]

        val input = Data.Builder()
            .putString("title", title)
            .putString("body", body)
            .build()

        val work = OneTimeWorkRequestBuilder<MessageWorker>()
            .setInputData(input)
            .build()

        WorkManager.getInstance(applicationContext).enqueue(work)
    }

    override fun onNewToken(token: String) {
        super.onNewToken(token)
        Log.d("FCMService", "New token: $token")
    }
}
