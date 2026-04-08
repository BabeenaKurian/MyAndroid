package com.example.myapplication.data.paging

import androidx.paging.ExperimentalPagingApi
import androidx.paging.LoadType
import androidx.paging.PagingState
import androidx.paging.RemoteMediator
import androidx.room.withTransaction
import com.example.myapplication.data.local.DataBase
import com.example.myapplication.data.local.PostEntity
import com.example.myapplication.data.mapper.toEntity
import com.example.myapplication.data.remote.api.ApiService

@OptIn(ExperimentalPagingApi::class)
class PostRemoteMediator(
    private val api: ApiService,
    private val db: DataBase
) : RemoteMediator<Int, PostEntity>() {

    override suspend fun load(
        loadType: LoadType,
        state: PagingState<Int, PostEntity>
    ): MediatorResult {

        val page = when (loadType) {

            LoadType.REFRESH -> 1

            LoadType.PREPEND -> return MediatorResult.Success(true)

            LoadType.APPEND -> {
                val lastItem = state.lastItemOrNull()
                if (lastItem == null) {
                    1
                } else {
                    (lastItem.id / state.config.pageSize) + 1
                }
            }
        }

        return try {

            val response = api.getPosts(page, state.config.pageSize)

            db.withTransaction {

                if (loadType == LoadType.REFRESH) {
                    db.postDao().clearPosts()
                }

                db.postDao().insertPosts(
                    response.map { it.toEntity() }
                )
            }

            MediatorResult.Success(
                endOfPaginationReached = response.isEmpty()
            )

        } catch (e: Exception) {
            MediatorResult.Error(e)
        }
    }
}