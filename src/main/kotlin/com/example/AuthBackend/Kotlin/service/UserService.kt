package com.example.AuthBackend.Kotlin.service

import com.example.AuthBackend.Kotlin.entity.User
import org.springframework.stereotype.Service


@Service
interface UserService {
    fun registerUser(user: User): User
}