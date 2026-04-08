package com.example.myapplication.domain.usecase

import androidx.paging.PagingData
import com.example.myapplication.data.remote.dto.PostDto
import com.example.myapplication.data.repository.PostRepository
import com.example.myapplication.domain.model.Post
import com.example.myapplication.domain.model.Resource
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetPostsUseCase @Inject constructor(val repository: PostRepository) {

     operator fun invoke():Flow<PagingData<Post>>{
        return repository.getPosts()
    }
}