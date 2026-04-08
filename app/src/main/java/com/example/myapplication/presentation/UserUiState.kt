package com.example.myapplication.presentation

import com.example.myapplication.domain.model.Post
import com.example.myapplication.domain.model.User

data class UserUiState (
    val isLoading:Boolean = false,
    val user:User? = null,
    val error:String? = null
)