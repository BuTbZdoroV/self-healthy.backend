package com.example.selfhealthy.model.dto.request

import java.time.LocalDateTime

data class ClientRequest(
    val id: Long? = null,
    val firstname: String? = null,
    val lastname: String? = null,
    val email: String? = null,
    val phone: String? = null,
    val createdAt: LocalDateTime? = null
)