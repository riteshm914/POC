package com.pocapp.di

import com.pocapp.users.data.remote.UserApiService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object ApiModule {
    @Provides @Singleton
    fun provideUsersApi(retrofit: Retrofit): UserApiService =
        retrofit.create(UserApiService::class.java)
}
