package com.pocapp.di

import com.pocapp.users.data.mapper.UserMapper
import com.pocapp.users.data.mapper.UserMapperImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class MapperModule {
    @Binds
    abstract fun bindUserMapper(impl: UserMapperImpl): UserMapper
}
