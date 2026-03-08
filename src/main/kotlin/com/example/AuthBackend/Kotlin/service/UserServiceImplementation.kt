package com.example.AuthBackend.Kotlin.service

import com.example.AuthBackend.Kotlin.entity.User
import com.example.AuthBackend.Kotlin.exceptions.UserAlreadyExistExceptions
import com.example.AuthBackend.Kotlin.repository.UserRepository
import jakarta.transaction.Transactional
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service

@Service
@Transactional
class UserServiceImplementation(private val userRepository: UserRepository,
                                private val passwordEncoder: PasswordEncoder
): UserService {
    override fun registerUser(user: User): User {

        val existingUser = userRepository.findByName(user.name)
        if (existingUser != null){
            throw UserAlreadyExistExceptions(message = "The user ${user.name} not exist")
        }
        user.password = passwordEncoder.encode(user.password)
        return userRepository.save(user)
    }
}