package com.example.myapplication.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import com.example.myapplication.domain.model.Post
import com.example.myapplication.domain.model.Resource
import com.example.myapplication.domain.usecase.GetPostsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject
import androidx.paging.cachedIn

@HiltViewModel
class PostViewModel @Inject constructor(private val getPostsUseCase: GetPostsUseCase):ViewModel(){
    val posts: Flow<PagingData<Post>> =
        getPostsUseCase()
            .cachedIn(viewModelScope)
/*
    val stateFlow:StateFlow<PostUiState> =
    getPostsUseCase().map { resource ->
        when(resource){
            is Resource.Success -> PostUiState(post = resource.data)
                is Resource.Error -> PostUiState(error = resource.message)
                    is Resource.Loading -> PostUiState(isLoading = true)
        }
    }
        .stateIn(scope = viewModelScope,
            initialValue = PostUiState(isLoading = true),
            started = SharingStarted.WhileSubscribed(5000))
*/

    /*
private val _stateFlow= MutableStateFlow(PostUiState())
    val stateFlow:StateFlow<PostUiState> = _stateFlow

     init {
         getPost()
     }

    fun getPost(){
        viewModelScope.launch{
            _stateFlow.value=_stateFlow.value.copy(isLoading = true,
                error = null)
            try {
               val posts= getPostsUseCase()
                when (posts){
                    is Resource.Error<*> ->_stateFlow.value = _stateFlow.value.copy(isLoading = false, error = posts.message)
                    is Resource.Success<*> -> _stateFlow.value = _stateFlow.value.copy(isLoading = false, post = posts.data)
                    is Resource.Loading<*> -> _stateFlow.value = _stateFlow.value.copy(isLoading = true)
                }

            }catch (e:Exception){
                e.printStackTrace()
                _stateFlow.value=_stateFlow.value.copy(isLoading = false,
                    error = e.message)
            }
        }
    }*/
}