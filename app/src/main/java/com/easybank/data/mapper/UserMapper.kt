package com.easybank.data.mapper

import com.easybank.data.remote.dto.UserDto
import com.easybank.domain.model.User

fun UserDto.toDomain(): User = User(
    id = id?:0,
    name = name.orEmpty(),
    username = username.orEmpty(),
    email = email.orEmpty(),
    phone = phone.orEmpty(),
    website = website.orEmpty(),
    city = address?.city.orEmpty(),
    companyName = company?.name.orEmpty()
)
