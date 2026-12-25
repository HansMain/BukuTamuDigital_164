package uts.pab.butadi_164.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import uts.pab.butadi_164.data.Guest
import uts.pab.butadi_164.databinding.ItemGuestBinding
import uts.pab.butadi_164.utils.DateUtils

class GuestAdapter(
    private var guestList_164: List<Guest>,
    private val onEditClick_164: (Guest) -> Unit,
    private val onDeleteClick_164: (Guest) -> Unit
) : RecyclerView.Adapter<GuestAdapter.GuestViewHolder>() {

    inner class GuestViewHolder(val binding_164: ItemGuestBinding) :
        RecyclerView.ViewHolder(binding_164.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): GuestViewHolder {
        val binding_164 = ItemGuestBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return GuestViewHolder(binding_164)
    }

    override fun onBindViewHolder(holder: GuestViewHolder, position: Int) {
        val guest_164 = guestList_164[position]
        holder.binding_164.apply {
            tvGuestName164.text = guest_164.nama_164
            tvGuestTimestamp164.text = DateUtils.formatDateTime(guest_164.timestamp_164)
            tvGuestAddress164.text = "Alamat: ${guest_164.alamat_164}"
            tvGuestPurpose164.text = "Keperluan: ${guest_164.keperluan_164}"

            btnEditGuest164.setOnClickListener {
                onEditClick_164(guest_164)
            }

            btnDeleteGuest164.setOnClickListener {
                onDeleteClick_164(guest_164)
            }

            root.setOnClickListener {
                onEditClick_164(guest_164)
            }
        }
    }

    override fun getItemCount(): Int = guestList_164.size

    fun updateData(newList_164: List<Guest>) {
        guestList_164 = newList_164
        notifyDataSetChanged()
    }
}

