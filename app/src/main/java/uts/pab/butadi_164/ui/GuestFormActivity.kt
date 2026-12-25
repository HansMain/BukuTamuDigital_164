package uts.pab.butadi_164.ui

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import uts.pab.butadi_164.data.AppDatabase
import uts.pab.butadi_164.data.Guest
import uts.pab.butadi_164.databinding.ActivityGuestFormBinding
import uts.pab.butadi_164.utils.DateUtils
import uts.pab.butadi_164.utils.SessionManager

class GuestFormActivity : AppCompatActivity() {

    private lateinit var binding_164: ActivityGuestFormBinding
    private lateinit var database_164: AppDatabase
    private lateinit var sessionManager_164: SessionManager

    private var currentUserId_164: Int = -1
    private var editGuestId_164: Int = -1
    private var existingGuest_164: Guest? = null

    companion object {
        const val EXTRA_GUEST_ID_164 = "extra_guest_id_164"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        sessionManager_164 = SessionManager(this)
        if (!sessionManager_164.isLoggedIn()) {
            finish()
            return
        }

        binding_164 = ActivityGuestFormBinding.inflate(layoutInflater)
        setContentView(binding_164.root)

        database_164 = AppDatabase.getDatabase(this)
        currentUserId_164 = sessionManager_164.getUserId()
        editGuestId_164 = intent.getIntExtra(EXTRA_GUEST_ID_164, -1)

        if (editGuestId_164 != -1) {
            setupEditMode_164()
        } else {
            val previewTime_164 = DateUtils.formatDateTime(System.currentTimeMillis())
            binding_164.tvFormTitle164.text = "FORM TAMBAH TAMU"
            binding_164.tvAutoTimestampInfo164.text =
                "Waktu kunjungan dicatat otomatis:\n$previewTime_164"
            binding_164.btnSaveGuest164.text = "SIMPAN DATA TAMU"
            binding_164.btnDeleteInForm164.visibility = View.GONE
        }

        binding_164.btnSaveGuest164.setOnClickListener {
            saveOrUpdateGuest_164()
        }

        binding_164.btnDeleteInForm164.setOnClickListener {
            confirmDeleteInForm_164()
        }

        binding_164.btnCancelForm164.setOnClickListener {
            finish()
        }
    }

    private fun setupEditMode_164() {
        binding_164.tvFormTitle164.text = "EDIT DATA TAMU"
        binding_164.btnSaveGuest164.text = "SIMPAN PERUBAHAN"
        binding_164.btnDeleteInForm164.visibility = View.VISIBLE

        lifecycleScope.launch(Dispatchers.IO) {
            val guest_164 = database_164.guestDao().getGuestById(editGuestId_164, currentUserId_164)
            withContext(Dispatchers.Main) {
                if (guest_164 == null) {
                    Toast.makeText(
                        this@GuestFormActivity,
                        "Data tamu tidak ditemukan!",
                        Toast.LENGTH_SHORT
                    ).show()
                    finish()
                    return@withContext
                }
                existingGuest_164 = guest_164
                binding_164.etGuestName164.setText(guest_164.nama_164)
                binding_164.etGuestAddress164.setText(guest_164.alamat_164)
                binding_164.etGuestPurpose164.setText(guest_164.keperluan_164)
                binding_164.tvAutoTimestampInfo164.text =
                    "Waktu kunjungan tercatat:\n${DateUtils.formatDateTime(guest_164.timestamp_164)}"
            }
        }
    }

    private fun saveOrUpdateGuest_164() {
        val nama_164 = binding_164.etGuestName164.text.toString().trim()
        val alamat_164 = binding_164.etGuestAddress164.text.toString().trim()
        val keperluan_164 = binding_164.etGuestPurpose164.text.toString().trim()

        if (nama_164.isEmpty()) {
            binding_164.etGuestName164.error = "Nama tamu tidak boleh kosong!"
            binding_164.etGuestName164.requestFocus()
            return
        }

        if (alamat_164.isEmpty()) {
            binding_164.etGuestAddress164.error = "Alamat tidak boleh kosong!"
            binding_164.etGuestAddress164.requestFocus()
            return
        }

        if (keperluan_164.isEmpty()) {
            binding_164.etGuestPurpose164.error = "Keperluan tidak boleh kosong!"
            binding_164.etGuestPurpose164.requestFocus()
            return
        }

        lifecycleScope.launch(Dispatchers.IO) {
            if (editGuestId_164 == -1) {
                // Mode Tambah: Pencatatan waktu otomatis menggunakan System.currentTimeMillis()
                val timestampOtomatis_164 = System.currentTimeMillis()
                val newGuest_164 = Guest(
                    user_id_164 = currentUserId_164,
                    nama_164 = nama_164,
                    alamat_164 = alamat_164,
                    keperluan_164 = keperluan_164,
                    timestamp_164 = timestampOtomatis_164
                )
                database_164.guestDao().insertGuest(newGuest_164)
                withContext(Dispatchers.Main) {
                    Toast.makeText(
                        this@GuestFormActivity,
                        "Tamu berhasil ditambahkan!",
                        Toast.LENGTH_SHORT
                    ).show()
                    finish()
                }
            } else {
                val oldGuest_164 = existingGuest_164 ?: return@launch
                val updatedGuest_164 = oldGuest_164.copy(
                    nama_164 = nama_164,
                    alamat_164 = alamat_164,
                    keperluan_164 = keperluan_164
                )
                database_164.guestDao().updateGuest(updatedGuest_164)
                withContext(Dispatchers.Main) {
                    Toast.makeText(
                        this@GuestFormActivity,
                        "Data tamu berhasil diperbarui!",
                        Toast.LENGTH_SHORT
                    ).show()
                    finish()
                }
            }
        }
    }

    private fun confirmDeleteInForm_164() {
        val guestToDelete_164 = existingGuest_164 ?: return
        AlertDialog.Builder(this)
            .setTitle("Hapus Data Tamu")
            .setMessage("Apakah Anda yakin ingin menghapus data tamu \"${guestToDelete_164.nama_164}\"?")
            .setPositiveButton("Ya, Hapus") { _, _ ->
                lifecycleScope.launch(Dispatchers.IO) {
                    database_164.guestDao().deleteGuest(guestToDelete_164)
                    withContext(Dispatchers.Main) {
                        Toast.makeText(
                            this@GuestFormActivity,
                            "Data tamu berhasil dihapus!",
                            Toast.LENGTH_SHORT
                        ).show()
                        finish()
                    }
                }
            }
            .setNegativeButton("Batal", null)
            .show()
    }
}

