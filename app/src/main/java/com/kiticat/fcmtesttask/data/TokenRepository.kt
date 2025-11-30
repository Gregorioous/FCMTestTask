package com.kiticat.fcmtesttask.data

import com.google.firebase.messaging.FirebaseMessaging
import kotlinx.coroutines.tasks.await

class TokenRepository(private val firebaseMessaging: FirebaseMessaging = FirebaseMessaging.getInstance()) {

    suspend fun fetchToken(): String {
        return firebaseMessaging.token.await()
    }
}
