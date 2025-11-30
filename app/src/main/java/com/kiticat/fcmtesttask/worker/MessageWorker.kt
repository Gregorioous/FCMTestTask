package com.kiticat.fcmtesttask.worker

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.kiticat.fcmtesttask.util.NotificationHelper
import timber.log.Timber

class MessageWorker(appContext: Context, params: WorkerParameters) : CoroutineWorker(appContext, params) {

    override suspend fun doWork(): Result {
        try {
            val title = inputData.getString("title")
            val body = inputData.getString("body")

            NotificationHelper.createChannel(applicationContext)

            Timber.d("MessageWorker: title=$title, body=$body")
            NotificationHelper.showNotification(applicationContext, title, body)
            return Result.success()
        } catch (e: Exception) {
            Timber.e(e, "MessageWorker failed")
            return Result.retry()
        }
    }
}
