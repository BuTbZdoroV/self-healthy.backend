package com.example.telegramservice.bot.model

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import java.time.LocalDateTime

@Entity
data class Person (
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,
    @Column(nullable = false, unique = true)
    var userName: String,
    var firstName: String,
    var lastName: String,
    var age: Int? = null,
    var createdAt: LocalDateTime = LocalDateTime.now(),
    var updatedAt: LocalDateTime? = null,
    @Enumerated(EnumType.STRING)
    var userState: UserState = UserState.START
)

enum class UserState {
    START,
    AWAITING_AGE,
    AWAITING_WISH,
    WISH_RECEIVED,
    COMPLETED
}
