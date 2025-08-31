package com.example.selfhealthy.model.entity

import jakarta.persistence.*
import jakarta.validation.constraints.Email
import jakarta.validation.constraints.Pattern
import lombok.Builder
import java.time.LocalDateTime

@Entity
class Client(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    @Column(nullable = false)
    val firstname: String? = null,
    val lastname: String? = null,
    @Column(unique = true)
    val email: String? = null,
    val phone: String? = null,
    val createdAt: LocalDateTime? = LocalDateTime.now(),

    @OneToMany(mappedBy = "client", cascade = [CascadeType.ALL], fetch = FetchType.LAZY)
    val appointments: MutableList<Appointment> = mutableListOf()
)