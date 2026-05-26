package com.pocapp.di

import com.pocapp.users.domain.repository.UsersRepository
import com.pocapp.users.data.repository.UsersRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    abstract fun bindUsersRepository(impl: UsersRepositoryImpl): UsersRepository
}
