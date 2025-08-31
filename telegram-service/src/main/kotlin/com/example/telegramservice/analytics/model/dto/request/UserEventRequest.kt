package com.example.telegramservice.analytics.model.dto.request

import com.example.telegramservice.analytics.model.entity.EventType
import java.time.LocalDateTime

data class UserEventRequest(
    val userName: String? = null,
    val userId: Long? = -1,
    val eventType: EventType
)
