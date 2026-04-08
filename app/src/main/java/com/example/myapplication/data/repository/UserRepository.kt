package com.example.myapplication.data.repository

import com.example.myapplication.domain.model.Resource
import com.example.myapplication.domain.model.User
import kotlinx.coroutines.flow.Flow

interface UserRepository {
    fun getUser(id: Int): Flow<Resource<User>>
}