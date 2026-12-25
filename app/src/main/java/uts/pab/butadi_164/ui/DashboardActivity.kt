package uts.pab.butadi_164.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import uts.pab.butadi_164.data.AppDatabase
import uts.pab.butadi_164.databinding.ActivityDashboardBinding
import uts.pab.butadi_164.utils.DateUtils
import uts.pab.butadi_164.utils.SessionManager

class DashboardActivity : AppCompatActivity() {

    private lateinit var binding_164: ActivityDashboardBinding
    private lateinit var database_164: AppDatabase
    private lateinit var sessionManager_164: SessionManager
    private var currentUserId_164: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        sessionManager_164 = SessionManager(this)
        if (!sessionManager_164.isLoggedIn()) {
            navigateToLogin_164()
            return
        }

        binding_164 = ActivityDashboardBinding.inflate(layoutInflater)
        setContentView(binding_164.root)

        database_164 = AppDatabase.getDatabase(this)
        currentUserId_164 = sessionManager_164.getUserId()
        val username_164 = sessionManager_164.getUsername()

        binding_164.tvWelcomeUser164.text = "Halo, $username_164!"
        binding_164.tvTodayDate164.text =
            "Tanggal Hari Ini: ${DateUtils.formatDateOnly(System.currentTimeMillis())}"

        binding_164.btnOpenGuestList164.setOnClickListener {
            val intent_164 = Intent(this, GuestListActivity::class.java)
            startActivity(intent_164)
        }

        binding_164.btnQuickAddGuest164.setOnClickListener {
            val intent_164 = Intent(this, GuestFormActivity::class.java)
            startActivity(intent_164)
        }

        binding_164.btnLogout164.setOnClickListener {
            confirmLogout_164()
        }
    }

    override fun onResume() {
        super.onResume()
        if (sessionManager_164.isLoggedIn()) {
            loadDashboardRecap_164()
        }
    }

    private fun loadDashboardRecap_164() {
        val startOfDay_164 = DateUtils.getStartOfTodayMillis()
        val endOfDay_164 = DateUtils.getEndOfTodayMillis()

        lifecycleScope.launch(Dispatchers.IO) {
            val todayGuestCount_164 = database_164.guestDao().getDailyGuestCount(
                userId_164 = currentUserId_164,
                startOfDay_164 = startOfDay_164,
                endOfDay_164 = endOfDay_164
            )
            val totalGuestCount_164 = database_164.guestDao().getTotalGuestCount(
                userId_164 = currentUserId_164
            )
            val allGuests_164 = database_164.guestDao().getGuestsByUser(
                userId_164 = currentUserId_164
            )

            val groupedByDate_164 = allGuests_164.groupBy { guest_164 ->
                DateUtils.formatDateOnly(guest_164.timestamp_164)
            }

            val recapText_164 = if (groupedByDate_164.isEmpty()) {
                "Belum ada data kunjungan tamu untuk akun Anda."
            } else {
                groupedByDate_164.entries.joinToString("\n") { (dateStr_164, guestsInDay_164) ->
                    "• $dateStr_164 : ${guestsInDay_164.size} Tamu"
                }
            }

            withContext(Dispatchers.Main) {
                binding_164.tvTodayGuestCount164.text = todayGuestCount_164.toString()
                binding_164.tvTotalGuestCount164.text = totalGuestCount_164.toString()
                binding_164.tvDailyRecapList164.text = recapText_164
            }
        }
    }

    private fun confirmLogout_164() {
        AlertDialog.Builder(this)
            .setTitle("Konfirmasi Logout")
            .setMessage("Apakah Anda yakin ingin keluar dari sesi akun ini?")
            .setPositiveButton("Ya, Logout") { _, _ ->
                sessionManager_164.clearSession()
                Toast.makeText(this, "Berhasil logout", Toast.LENGTH_SHORT).show()
                navigateToLogin_164()
            }
            .setNegativeButton("Batal", null)
            .show()
    }

    private fun navigateToLogin_164() {
        val intent_164 = Intent(this, LoginActivity::class.java)
        intent_164.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent_164)
        finish()
    }
}

