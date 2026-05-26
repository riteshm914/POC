package com.pocapp

import com.google.common.truth.Truth.assertThat
import org.junit.Test
import com.pocapp.users.data.mapper.UserMapperImpl
import com.pocapp.users.data.remote.dto.UserDto

class UserMapperImplTest {
    private val mapper = UserMapperImpl()

    @Test fun maps_dto_to_domain() {
        val dto = UserDto(1,"abc","xyz","u","test@test.com","2020-01-01", null, null, null, null, null)
        val domain = mapper.toDomain(dto)
        assertThat(domain.name).isEqualTo("abc")
        assertThat(domain.email).isEqualTo("test@test.com")
    }
}
