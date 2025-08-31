package com.example.selfhealthy.model.dto.mapper

import com.example.selfhealthy.model.dto.request.AppointmentRequest
import com.example.selfhealthy.model.dto.request.ClientRequest
import com.example.selfhealthy.model.dto.response.AppointmentResponse
import com.example.selfhealthy.model.dto.response.ClientResponse
import com.example.selfhealthy.model.entity.Appointment
import com.example.selfhealthy.model.entity.Client
import com.example.selfhealthy.service.utils.Validator
import org.springframework.http.HttpStatus
import org.springframework.web.server.ResponseStatusException
import java.time.LocalDateTime
import java.util.regex.Pattern

fun AppointmentRequest.toEntity(client: Client? = null): Appointment {
    return Appointment(
        id = this.id,
        appointmentDate = this.appointmentDate,
        serviceType = this.serviceType,
        notes = this.notes,
        createdAt = LocalDateTime.now(),
        client = client,
    )
}

fun Appointment.toResponse(): AppointmentResponse {
    return AppointmentResponse(
        id = this.id,
        appointmentDate = this.appointmentDate,
        serviceType = this.serviceType,
        notes = this.notes,
        createdAt = this.createdAt,
        client = client?.let {
            ClientResponse(
                id = it.id,
                firstname = it.firstname,
                lastname = it.lastname,
                email = it.email,
                phone = it.phone,
                createdAt = it.createdAt,
                appointments = it.appointments.map { appointment -> AppointmentResponse(id = appointment.id) }
            )
        }
    )
}


fun ClientRequest.toEntity(): Client {
    return Client(
        id = this.id,
        firstname = this.firstname,
        lastname = this.lastname,
        email = this.email,
        phone = this.phone,
        createdAt = LocalDateTime.now()
    )
}

fun Client.toResponse(): ClientResponse {
    return ClientResponse(
        id = this.id,
        firstname = this.firstname,
        lastname = this.lastname,
        email = this.email,
        phone = this.phone,
        createdAt = this.createdAt,
        appointments = this.appointments.map { appointment ->
            AppointmentResponse(
                id = appointment.id,
                appointmentDate = appointment.appointmentDate,
                serviceType = appointment.serviceType,
                notes = appointment.notes,
                createdAt = appointment.createdAt,
            )
        }

    )
}
