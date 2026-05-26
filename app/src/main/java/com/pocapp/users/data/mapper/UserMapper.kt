package com.pocapp.users.data.mapper

import com.pocapp.users.data.remote.dto.UserDto
import com.pocapp.users.domain.model.User
import javax.inject.Inject

interface UserMapper {
    fun toDomain(dto: UserDto): User
    fun toDomain(list: List<UserDto>): List<User> = list.map(::toDomain)
}

class UserMapperImpl @Inject constructor() : UserMapper {
    override fun toDomain(dto: UserDto): User = User(
        id = dto.id,
        name = dto.name,
        company = dto.company,
        username = dto.username,
        email = dto.email,
        address = dto.address,
        zip = dto.zip,
        state = dto.state,
        country = dto.country,
        phone = dto.phone,
        photo = dto.photo
    )
}
