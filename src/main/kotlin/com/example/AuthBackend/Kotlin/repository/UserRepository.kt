package com.example.AuthBackend.Kotlin.repository

import com.example.AuthBackend.Kotlin.entity.User
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface UserRepository : JpaRepository<User, Long> {

    fun findByName(name: String?): User?
}