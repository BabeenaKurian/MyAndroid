package com.example.myapplication.presentation

import com.example.myapplication.data.remote.dto.PostDto
import com.example.myapplication.domain.model.Post

data class PostUiState(
    val isLoading:Boolean = false,
    val post:List<Post> = emptyList(),
    val error:String? = null
)
