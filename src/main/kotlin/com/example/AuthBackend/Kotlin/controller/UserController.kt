package com.example.AuthBackend.Kotlin.controller

import com.example.AuthBackend.Kotlin.entity.User
import com.example.AuthBackend.Kotlin.service.UserService
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import java.nio.file.attribute.UserPrincipalNotFoundException

@RestController
@RequestMapping("/api/users")
class UserController(private val userService: UserService) {

    @PostMapping("/register")
    fun registerUser(@Valid @RequestBody user: User): ResponseEntity<User>{
        return  try {
            val saveUser = userService.registerUser(user)
            ResponseEntity.status(HttpStatus.CREATED).body(saveUser)
        }catch (e: UserPrincipalNotFoundException){
            ResponseEntity.status(HttpStatus.CONFLICT).build()
        }
    }
}