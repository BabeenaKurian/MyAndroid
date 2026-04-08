package com.example.myapplication.data.repository

import com.example.myapplication.data.local.UserDao
import com.example.myapplication.data.mapper.toDomain
import com.example.myapplication.data.mapper.toEntity
import com.example.myapplication.data.remote.api.UserApi
import com.example.myapplication.domain.model.Resource
import com.example.myapplication.domain.model.User
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class UserRepositoryImpl @Inject constructor(
    private val userDao: UserDao,
    private val userApi: UserApi
) : UserRepository {

    override fun getUser(id: Int): Flow<Resource<User>> = flow {

        emit(Resource.Loading())

        try {
            val response = userApi.getUser(id)
            val entity = response.data.toEntity()

            userDao.clearUser()
            userDao.insertUsers(listOf(entity))

        } catch (e: Exception) {
            emit(Resource.Error("Failed to fetch from network"))
        }
        userDao.getUser()
            .map { list -> list.firstOrNull()?.toDomain() }
            .collect { user ->
                if (user != null) {
                    emit(Resource.Success(user))
                } else {
                    emit(Resource.Error("User not found"))
                }
            }
    }
}