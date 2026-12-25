package uts.pab.butadi_164.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import uts.pab.butadi_164.data.AppDatabase
import uts.pab.butadi_164.databinding.ActivityLoginBinding
import uts.pab.butadi_164.utils.SessionManager

class LoginActivity : AppCompatActivity() {

    private lateinit var binding_164: ActivityLoginBinding
    private lateinit var database_164: AppDatabase
    private lateinit var sessionManager_164: SessionManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        sessionManager_164 = SessionManager(this)
        if (sessionManager_164.isLoggedIn()) {
            navigateToDashboard_164()
            return
        }

        binding_164 = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding_164.root)

        database_164 = AppDatabase.getDatabase(this)

        binding_164.btnLogin164.setOnClickListener {
            performLogin_164()
        }

        binding_164.tvGoToRegister164.setOnClickListener {
            val intent_164 = Intent(this, RegisterActivity::class.java)
            startActivity(intent_164)
        }
    }

    private fun performLogin_164() {
        val username_164 = binding_164.etUsername164.text.toString().trim()
        val password_164 = binding_164.etPassword164.text.toString().trim()

        if (username_164.isEmpty()) {
            binding_164.etUsername164.error = "Username tidak boleh kosong!"
            binding_164.etUsername164.requestFocus()
            return
        }

        if (password_164.isEmpty()) {
            binding_164.etPassword164.error = "Password tidak boleh kosong!"
            binding_164.etPassword164.requestFocus()
            return
        }

        lifecycleScope.launch(Dispatchers.IO) {
            val user_164 = database_164.userDao().loginUser(username_164, password_164)
            withContext(Dispatchers.Main) {
                if (user_164 != null) {
                    sessionManager_164.saveSession(user_164.id_164, user_164.username_164)
                    Toast.makeText(
                        this@LoginActivity,
                        "Login berhasil! Selamat datang, ${user_164.username_164}",
                        Toast.LENGTH_SHORT
                    ).show()
                    navigateToDashboard_164()
                } else {
                    Toast.makeText(
                        this@LoginActivity,
                        "Username atau Password salah!",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }
    }

    private fun navigateToDashboard_164() {
        val intent_164 = Intent(this, DashboardActivity::class.java)
        startActivity(intent_164)
        finish()
    }
}

