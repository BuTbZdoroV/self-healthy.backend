package com.example.selfhealthy.model.dto.response

import com.example.selfhealthy.model.entity.Appointment
import java.time.LocalDateTime

data class ClientResponse(
    val id: Long? = null,
    val firstname: String? = null,
    val lastname: String? = null,
    val email: String? = null,
    val phone: String? = null,
    val createdAt: LocalDateTime? = null,
    val appointments: List<AppointmentResponse>? = mutableListOf()
)