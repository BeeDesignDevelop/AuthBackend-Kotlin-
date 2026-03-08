package com.example.AuthBackend.Kotlin.entity

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table
import jakarta.validation.constraints.NotBlank

@Entity
@Table(name = "login_request")
class LoginRequest {
    @Id
    @field:NotBlank(message = "el campo nombre no debe estar vacio")
    @Column(name = "NOMBRE", nullable = false)
    var name: String? = null

    @field:NotBlank(message = "el campo password no debe estar vacio")
    @Column(name = "password", nullable = false)
    var password: String? = null
}