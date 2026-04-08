package com.example.myapplication.domain.usecase

import androidx.paging.PagingData
import com.example.myapplication.data.repository.UserRepository
import com.example.myapplication.data.repository.UserRepositoryImpl
import com.example.myapplication.domain.model.Post
import com.example.myapplication.domain.model.Resource
import com.example.myapplication.domain.model.User
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetUserUseCse @Inject constructor(val repository: UserRepository) {
    operator fun invoke(id: Int): Flow<Resource<User>> {
        return repository.getUser(3)
    }
}