package com.example.myapplication.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.myapplication.data.remote.dto.UserDto
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDao {

     @Query("SELECT * FROM USER")
    fun getUser():Flow<List<UserEntity>>

    @Query("DELETE FROM USER")
    suspend fun clearUser()

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUsers(user: List<UserEntity>)
}