package com.example.myapplication.data.local

import androidx.paging.PagingSource
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface PostDao {

   /* @Query("SELECT * FROM POST")
    fun getPost():Flow<List<PostEntity>>*/

    @Query("SELECT * FROM POST order by id asc")
    fun pagingSource():PagingSource<Int,PostEntity>

    @Query("DELETE FROM POST")
    suspend fun clearPosts()

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPosts(posts: List<PostEntity>)
}