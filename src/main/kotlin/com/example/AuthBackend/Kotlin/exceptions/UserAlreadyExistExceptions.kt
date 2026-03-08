package com.example.AuthBackend.Kotlin.exceptions

import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.ResponseStatus


@ResponseStatus(HttpStatus.CONFLICT)
class UserAlreadyExistExceptions(message: String): RuntimeException(message)