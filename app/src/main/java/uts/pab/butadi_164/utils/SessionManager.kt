package uts.pab.butadi_164.utils

import android.content.Context
import android.content.SharedPreferences

class SessionManager(context_164: Context) {

    private val prefs_164: SharedPreferences =
        context_164.getSharedPreferences(PREF_NAME_164, Context.MODE_PRIVATE)

    companion object {
        private const val PREF_NAME_164 = "buku_tamu_session_164"
        private const val KEY_IS_LOGGED_IN_164 = "is_logged_in_164"
        private const val KEY_USER_ID_164 = "user_id"
        private const val KEY_USERNAME_164 = "username_164"
    }

    fun saveSession(userId_164: Int, username_164: String) {
        val editor_164 = prefs_164.edit()
        editor_164.putBoolean(KEY_IS_LOGGED_IN_164, true)
        editor_164.putInt(KEY_USER_ID_164, userId_164)
        editor_164.putString(KEY_USERNAME_164, username_164)
        editor_164.apply()
    }

    fun isLoggedIn(): Boolean {
        return prefs_164.getBoolean(KEY_IS_LOGGED_IN_164, false) && getUserId() != -1
    }

    fun getUserId(): Int {
        return prefs_164.getInt(KEY_USER_ID_164, -1)
    }

    fun getUsername(): String {
        return prefs_164.getString(KEY_USERNAME_164, "User") ?: "User"
    }

    fun clearSession() {
        val editor_164 = prefs_164.edit()
        editor_164.clear()
        editor_164.apply()
    }
}

