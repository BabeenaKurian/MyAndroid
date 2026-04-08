package com.example.myapplication.data.mapper

import com.example.myapplication.data.local.UserEntity
import com.example.myapplication.data.remote.dto.UserDto
import com.example.myapplication.domain.model.User

fun UserDto.toEntity():UserEntity{
    return UserEntity(id=id,
        firstName = first_name,
        lastName = last_name,
        avatar=avatar,
        email = email)
}

fun UserEntity.toDomain():User{
    return User(id=id,
        FullName = "$firstName"+"$lastName",
        email = email,
        avatar=avatar)
}