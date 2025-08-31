package com.example.selfhealthy.model.dto.request

import com.example.selfhealthy.model.entity.AppointmentStatus
import com.fasterxml.jackson.annotation.JsonFormat
import jakarta.validation.constraints.Future
import org.jetbrains.annotations.NotNull
import java.time.LocalDateTime

data class AppointmentRequest(
    val id: Long? = null,
    val appointmentDate: LocalDateTime? = null,
    val serviceType: String? = null,
    val notes: String? = null,
    val createdAt: LocalDateTime? = LocalDateTime.now(),
    val client: ClientRequest? = null,
    val status: AppointmentStatus? = null,
)
