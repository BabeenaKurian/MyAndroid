package com.example.myapplication.data.repository

import androidx.paging.ExperimentalPagingApi
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.map
import com.example.myapplication.data.local.DataBase
import com.example.myapplication.data.local.PostDao
import com.example.myapplication.data.mapper.toDomain
import com.example.myapplication.data.mapper.toEntity
import com.example.myapplication.data.paging.PostRemoteMediator
import com.example.myapplication.data.remote.api.ApiService
import com.example.myapplication.data.remote.dto.PostDto
import com.example.myapplication.domain.model.Post
import com.example.myapplication.domain.model.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart
import javax.inject.Inject

class PostRepository @Inject constructor(
    private val apiService: ApiService,
    private val db: DataBase
) {

    @OptIn(ExperimentalPagingApi::class)
    fun getPosts(): Flow<PagingData<Post>> =
        Pager(
            config = PagingConfig(
                pageSize = 20,
                enablePlaceholders = false
            ),
            remoteMediator = PostRemoteMediator(
                api = apiService,
                db = db
            ),
            pagingSourceFactory = {
                db.postDao().pagingSource()
            }
        ).flow
            .map { pagingData ->
                pagingData.map { entity ->
                    entity.toDomain()
                }
            }
}

  /*      dao.getPost()
            .map { entities ->
                Resource.Success(entities.map { it.toDomain() })
            }
            .onStart {
                try {
                    val response = apiService.getPosts()
                    dao.clearPosts()
                    dao.insertPosts(response.map { it.toEntity() })
                } catch (e: Exception) {
                    // ignore — show cached
                }
            }*/
 /*   suspend fun getPost():Resource<List<Post>>{
       return try{
            val response = apiService.getPosts()
           val post=response.map { it.toDomain() }
            Resource.Success(post)
        }catch (e:Exception){
            Resource.Error(e.message.toString())
        }
    }*/