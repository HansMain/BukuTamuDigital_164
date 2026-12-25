package uts.pab.butadi_164.data

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "user_164",
    indices = [Index(value = ["username"], unique = true)]
)
data class User(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    val id_164: Int = 0,

    @ColumnInfo(name = "username")
    val username_164: String,

    @ColumnInfo(name = "password")
    val password_164: String
)

