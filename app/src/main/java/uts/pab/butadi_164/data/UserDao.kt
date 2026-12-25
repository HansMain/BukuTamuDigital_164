package uts.pab.butadi_164.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface UserDao {

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun registerUser(user_164: User): Long

    @Query("SELECT * FROM user_164 WHERE username = :username_164 LIMIT 1")
    suspend fun getUserByUsername(username_164: String): User?

    @Query("SELECT * FROM user_164 WHERE username = :username_164 AND password = :password_164 LIMIT 1")
    suspend fun loginUser(username_164: String, password_164: String): User?

    @Query("SELECT * FROM user_164 WHERE id = :userId_164 LIMIT 1")
    suspend fun getUserById(userId_164: Int): User?
}

