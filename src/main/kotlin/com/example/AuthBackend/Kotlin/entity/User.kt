package com.example.AuthBackend.Kotlin.entity

import com.fasterxml.jackson.annotation.JsonPropertyOrder
import jakarta.persistence.*
import jakarta.validation.constraints.NotEmpty

@Entity
@Table(name = "users")
@JsonPropertyOrder("id", "name", "lastname", "password")
class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    var id: Long? = null

    @field:NotEmpty(message = "the field name must not empty")
    @Column(name = "NOMBRE", nullable = false)
    var name: String? = null

    @field:NotEmpty(message = "the field lastname must not empty")
    @Column(name = "lastname", nullable = false)
    var lastname: String? = null

    @field:NotEmpty(message = "the field password must not empty")
    @Column(name = "password", nullable = false)
    var password: String? = null
}