package uts.pab.butadi_164.ui

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import uts.pab.butadi_164.data.AppDatabase
import uts.pab.butadi_164.data.Guest
import uts.pab.butadi_164.databinding.ActivityGuestListBinding
import uts.pab.butadi_164.utils.SessionManager

class GuestListActivity : AppCompatActivity() {

    private lateinit var binding_164: ActivityGuestListBinding
    private lateinit var database_164: AppDatabase
    private lateinit var sessionManager_164: SessionManager
    private lateinit var guestAdapter_164: GuestAdapter
    private var currentUserId_164: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        sessionManager_164 = SessionManager(this)
        if (!sessionManager_164.isLoggedIn()) {
            finish()
            return
        }

        binding_164 = ActivityGuestListBinding.inflate(layoutInflater)
        setContentView(binding_164.root)

        database_164 = AppDatabase.getDatabase(this)
        currentUserId_164 = sessionManager_164.getUserId()

        setupRecyclerView_164()
        setupListeners_164()
    }

    override fun onResume() {
        super.onResume()
        val currentQuery_164 = binding_164.etSearchGuest164.text.toString().trim()
        loadGuests_164(currentQuery_164)
    }

    private fun setupRecyclerView_164() {
        guestAdapter_164 = GuestAdapter(
            guestList_164 = emptyList(),
            onEditClick_164 = { guest_164 ->
                val intent_164 = Intent(this, GuestFormActivity::class.java)
                intent_164.putExtra(GuestFormActivity.EXTRA_GUEST_ID_164, guest_164.id_164)
                startActivity(intent_164)
            },
            onDeleteClick_164 = { guest_164 ->
                confirmDeleteGuest_164(guest_164)
            }
        )

        binding_164.rvGuests164.apply {
            layoutManager = LinearLayoutManager(this@GuestListActivity)
            adapter = guestAdapter_164
        }
    }

    private fun setupListeners_164() {
        binding_164.btnBackDashboard164.setOnClickListener {
            finish()
        }

        binding_164.btnAddGuest164.setOnClickListener {
            val intent_164 = Intent(this, GuestFormActivity::class.java)
            startActivity(intent_164)
        }

        binding_164.btnClearSearch164.setOnClickListener {
            binding_164.etSearchGuest164.setText("")
        }

        binding_164.etSearchGuest164.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val query_164 = s?.toString()?.trim() ?: ""
                binding_164.btnClearSearch164.visibility =
                    if (query_164.isNotEmpty()) View.VISIBLE else View.GONE
                loadGuests_164(query_164)
            }

            override fun afterTextChanged(s: Editable?) {}
        })
    }

    private fun loadGuests_164(keyword_164: String) {
        lifecycleScope.launch(Dispatchers.IO) {
            val guests_164 = if (keyword_164.isEmpty()) {
                database_164.guestDao().getGuestsByUser(currentUserId_164)
            } else {
                database_164.guestDao().searchGuestsByUser(currentUserId_164, keyword_164)
            }

            withContext(Dispatchers.Main) {
                guestAdapter_164.updateData(guests_164)
                binding_164.tvListSummary164.text =
                    "Menampilkan ${guests_164.size} data tamu"

                if (guests_164.isEmpty()) {
                    binding_164.rvGuests164.visibility = View.GONE
                    binding_164.tvEmptyState164.visibility = View.VISIBLE
                    binding_164.tvEmptyState164.text = if (keyword_164.isEmpty()) {
                        "Belum ada data tamu.\nKlik tombol '+ Tambah Tamu' untuk mencatat tamu baru."
                    } else {
                        "Tidak ditemukan data tamu dengan kata kunci \"$keyword_164\"."
                    }
                } else {
                    binding_164.rvGuests164.visibility = View.VISIBLE
                    binding_164.tvEmptyState164.visibility = View.GONE
                }
            }
        }
    }

    private fun confirmDeleteGuest_164(guest_164: Guest) {
        AlertDialog.Builder(this)
            .setTitle("Hapus Data Tamu")
            .setMessage("Apakah Anda yakin ingin menghapus data tamu \"${guest_164.nama_164}\"?")
            .setPositiveButton("Hapus") { _, _ ->
                lifecycleScope.launch(Dispatchers.IO) {
                    database_164.guestDao().deleteGuest(guest_164)
                    withContext(Dispatchers.Main) {
                        Toast.makeText(
                            this@GuestListActivity,
                            "Data tamu berhasil dihapus",
                            Toast.LENGTH_SHORT
                        ).show()
                        val currentQuery_164 =
                            binding_164.etSearchGuest164.text.toString().trim()
                        loadGuests_164(currentQuery_164)
                    }
                }
            }
            .setNegativeButton("Batal", null)
            .show()
    }
}

