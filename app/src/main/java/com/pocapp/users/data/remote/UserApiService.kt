package com.pocapp.users.data.remote

import com.pocapp.users.data.remote.dto.UserDto
import retrofit2.http.GET

interface UserApiService {
    @GET("users")
    suspend fun getUsers(): List<UserDto>
}
