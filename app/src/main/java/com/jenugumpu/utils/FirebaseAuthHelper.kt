package com.jenugumpu.utils

import android.content.Context
import android.content.SharedPreferences
import javax.inject.Inject
import javax.inject.Singleton

data class LocalUser(val email: String)

@Singleton
class FirebaseAuthHelper @Inject constructor(
    context: Context
) {
    private val prefs: SharedPreferences =
        context.applicationContext.getSharedPreferences("jenu_auth", Context.MODE_PRIVATE)

    val currentUser: LocalUser?
        get() {
            val email = prefs.getString("logged_in_email", null) ?: return null
            return LocalUser(email)
        }

    val isLoggedIn: Boolean get() = currentUser != null

    suspend fun login(email: String, password: String): Result<LocalUser> {
        val storedPass = prefs.getString("user_pass_$email", null)
        return if (storedPass != null && storedPass == password) {
            prefs.edit().putString("logged_in_email", email).apply()
            Result.success(LocalUser(email))
        } else {
            Result.failure(Exception("Invalid email or password"))
        }
    }

    suspend fun register(email: String, password: String): Result<LocalUser> {
        if (prefs.contains("user_pass_$email")) {
            return Result.failure(Exception("An account with this email already exists"))
        }
        prefs.edit()
            .putString("user_pass_$email", password)
            .putString("logged_in_email", email)
            .apply()
        return Result.success(LocalUser(email))
    }

    fun logout() {
        prefs.edit().remove("logged_in_email").apply()
    }
}
