package com.example.myapplication.data.remote.api

import com.example.myapplication.data.remote.dto.PostDto
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    @GET("posts")
    suspend fun getPosts(
        @Query("page") page: Int,
        @Query("limit") limit: Int
    ): List<PostDto>
    //suspend fun getPosts(): List<PostDto>
}