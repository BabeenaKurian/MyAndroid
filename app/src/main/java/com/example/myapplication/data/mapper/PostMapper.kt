package com.example.myapplication.data.mapper

import com.example.myapplication.data.local.PostDao
import com.example.myapplication.data.local.PostEntity
import com.example.myapplication.data.remote.dto.PostDto
import com.example.myapplication.domain.model.Post

fun PostDto.toDomain(): Post {
    return Post(id=id,
        title=title,
        body=body)
}

fun PostDto.toEntity():PostEntity{
    return PostEntity(
        id=id,
        title=title,
        body=body
    )
}
fun PostEntity.toDomain():Post{
   return Post(id=id,
    title=title,
    body=body)
}