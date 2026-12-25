package uts.pab.butadi_164.data

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "guest_164",
    foreignKeys = [
        ForeignKey(
            entity = User::class,
            parentColumns = ["id"],
            childColumns = ["user_id"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index(value = ["user_id"])]
)
data class Guest(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    val id_164: Int = 0,

    @ColumnInfo(name = "user_id")
    val user_id_164: Int,

    @ColumnInfo(name = "nama")
    val nama_164: String,

    @ColumnInfo(name = "alamat")
    val alamat_164: String,

    @ColumnInfo(name = "keperluan")
    val keperluan_164: String,

    @ColumnInfo(name = "timestamp")
    val timestamp_164: Long
)

