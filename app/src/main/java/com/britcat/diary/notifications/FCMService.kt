package com.britcat.diary.notifications

import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage

/**
 * Firebase Cloud Messaging service.
 * Handles push notifications for shared cat profile events.
 * 
 * Stage A: placeholder. Full implementation in Stage Е.
 */
class FCMService : FirebaseMessagingService() {

    override fun onNewToken(token: String) {
        super.onNewToken(token)
        // TODO: Save token to Firestore for the current user (Stage Е)
    }

    override fun onMessageReceived(message: RemoteMessage) {
        super.onMessageReceived(message)
        // TODO: Show notification (Stage Е)
    }
}
