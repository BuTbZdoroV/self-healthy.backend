package com.example.selfhealthy.model.dto.response

import com.example.selfhealthy.model.entity.Client
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import java.time.LocalDateTime


data class AppointmentResponse(
    val id: Long? = null,
    val appointmentDate: LocalDateTime? = null,
    val serviceType: String? = null,
    val notes: String? = null,
    val createdAt: LocalDateTime? = LocalDateTime.now(),
    val client: ClientResponse? = null
)