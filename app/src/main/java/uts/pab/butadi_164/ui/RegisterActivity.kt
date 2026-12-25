package uts.pab.butadi_164.ui

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import uts.pab.butadi_164.data.AppDatabase
import uts.pab.butadi_164.data.User
import uts.pab.butadi_164.databinding.ActivityRegisterBinding

class RegisterActivity : AppCompatActivity() {

    private lateinit var binding_164: ActivityRegisterBinding
    private lateinit var database_164: AppDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding_164 = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding_164.root)

        database_164 = AppDatabase.getDatabase(this)

        binding_164.btnRegister164.setOnClickListener {
            performRegister_164()
        }

        binding_164.tvBackToLogin164.setOnClickListener {
            finish()
        }
    }

    private fun performRegister_164() {
        val username_164 = binding_164.etRegUsername164.text.toString().trim()
        val password_164 = binding_164.etRegPassword164.text.toString().trim()
        val confirmPassword_164 = binding_164.etRegConfirmPassword164.text.toString().trim()

        if (username_164.isEmpty()) {
            binding_164.etRegUsername164.error = "Username tidak boleh kosong!"
            binding_164.etRegUsername164.requestFocus()
            return
        }

        if (password_164.isEmpty()) {
            binding_164.etRegPassword164.error = "Password tidak boleh kosong!"
            binding_164.etRegPassword164.requestFocus()
            return
        }

        if (password_164.length < 6) {
            binding_164.etRegPassword164.error = "Password minimal 6 karakter!"
            binding_164.etRegPassword164.requestFocus()
            return
        }

        if (confirmPassword_164.isEmpty()) {
            binding_164.etRegConfirmPassword164.error = "Konfirmasi password tidak boleh kosong!"
            binding_164.etRegConfirmPassword164.requestFocus()
            return
        }

        if (password_164 != confirmPassword_164) {
            binding_164.etRegConfirmPassword164.error = "Konfirmasi password tidak cocok!"
            binding_164.etRegConfirmPassword164.requestFocus()
            return
        }

        lifecycleScope.launch(Dispatchers.IO) {
            val existingUser_164 = database_164.userDao().getUserByUsername(username_164)
            if (existingUser_164 != null) {
                withContext(Dispatchers.Main) {
                    binding_164.etRegUsername164.error = "Username sudah terdaftar, gunakan yang lain!"
                    binding_164.etRegUsername164.requestFocus()
                    Toast.makeText(
                        this@RegisterActivity,
                        "Username '$username_164' sudah digunakan!",
                        Toast.LENGTH_SHORT
                    ).show()
                }
                return@launch
            }

            val newUser_164 = User(
                username_164 = username_164,
                password_164 = password_164
            )
            database_164.userDao().registerUser(newUser_164)

            withContext(Dispatchers.Main) {
                Toast.makeText(
                    this@RegisterActivity,
                    "Registrasi berhasil! Silakan login.",
                    Toast.LENGTH_SHORT
                ).show()
                finish()
            }
        }
    }
}

