package com.example.telegramservice.analytics.model.entity

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.time.LocalDateTime

// Простая таблица в той же БД
@Entity
@Table(name = "user_events")
data class UserEvent(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,
    @Column(nullable = false)
    val userName: String,
    @Column(nullable = false)
    val eventType: EventType, // "start", "age_input", "wish_submitted"
    val createdAt: LocalDateTime = LocalDateTime.now()
)

enum class EventType {
    CREATE_USER,
    CREATE_USER_FAILED,
    UPDATE_USER,
    UPDATE_USER_AGE,
    SAVE_WISH,
    COMMAND_START,
    COMMAND_HELP,
    COMMAND_MAGIC,
    COMMAND_AGE,
    COMMAND_WISH,
    COMMAND_UNKNOWN,
}