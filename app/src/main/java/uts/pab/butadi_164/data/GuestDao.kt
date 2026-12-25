package uts.pab.butadi_164.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

@Dao
interface GuestDao {

    @Insert
    suspend fun insertGuest(guest_164: Guest): Long

    @Update
    suspend fun updateGuest(guest_164: Guest)

    @Delete
    suspend fun deleteGuest(guest_164: Guest)

    @Query("SELECT * FROM guest_164 WHERE user_id = :userId_164 ORDER BY timestamp DESC")
    suspend fun getGuestsByUser(userId_164: Int): List<Guest>

    @Query("SELECT * FROM guest_164 WHERE id = :guestId_164 AND user_id = :userId_164 LIMIT 1")
    suspend fun getGuestById(guestId_164: Int, userId_164: Int): Guest?

    @Query(
        """
        SELECT * FROM guest_164 
        WHERE user_id = :userId_164 
        AND (
            nama LIKE '%' || :keyword_164 || '%' 
            OR alamat LIKE '%' || :keyword_164 || '%' 
            OR keperluan LIKE '%' || :keyword_164 || '%'
        )
        ORDER BY timestamp DESC
        """
    )
    suspend fun searchGuestsByUser(userId_164: Int, keyword_164: String): List<Guest>

    @Query(
        """
        SELECT COUNT(*) FROM guest_164 
        WHERE user_id = :userId_164 
        AND timestamp BETWEEN :startOfDay_164 AND :endOfDay_164
        """
    )
    suspend fun getDailyGuestCount(
        userId_164: Int,
        startOfDay_164: Long,
        endOfDay_164: Long
    ): Int

    @Query("SELECT COUNT(*) FROM guest_164 WHERE user_id = :userId_164")
    suspend fun getTotalGuestCount(userId_164: Int): Int
}

