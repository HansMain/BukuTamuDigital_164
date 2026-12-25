package uts.pab.butadi_164.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [User::class, Guest::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun userDao(): UserDao
    abstract fun guestDao(): GuestDao

    companion object {
        @Volatile
        private var instance_164: AppDatabase? = null

        fun getDatabase(context_164: Context): AppDatabase {
            return instance_164 ?: synchronized(this) {
                val db_164 = Room.databaseBuilder(
                    context_164.applicationContext,
                    AppDatabase::class.java,
                    "buku_tamu_db_164"
                ).build()
                instance_164 = db_164
                db_164
            }
        }
    }
}

