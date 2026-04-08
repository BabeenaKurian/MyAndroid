package com.example.myapplication.data.remote.api

import com.example.myapplication.data.remote.dto.UserDto
import com.example.myapplication.data.remote.dto.UserResponseDto
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface UserApi {
    @GET("users/{id}")
    suspend fun getUser(@Path("id")id:Int): UserResponseDto
}