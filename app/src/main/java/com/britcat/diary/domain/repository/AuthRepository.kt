package com.britcat.diary.domain.repository

import com.britcat.diary.domain.model.User
import kotlinx.coroutines.flow.Flow

/**
 * Repository interface for authentication operations.
 */
interface AuthRepository {

    suspend fun getCurrentUser(): User?

    fun observeCurrentUser(): Flow<User?>

    suspend fun signInWithGoogle(idToken: String): Result<User>

    suspend fun signInWithEmail(email: String, password: String): Result<User>

    suspend fun registerWithEmail(email: String, password: String, name: String): Result<User>

    suspend fun signOut()

    suspend fun updateFCMToken(token: String): Result<Unit>
}
