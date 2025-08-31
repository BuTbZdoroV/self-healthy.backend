package com.example.selfhealthy.service

import com.example.selfhealthy.model.dto.mapper.toEntity
import com.example.selfhealthy.model.dto.mapper.toResponse
import com.example.selfhealthy.model.dto.request.AppointmentRequest
import com.example.selfhealthy.model.dto.request.ClientRequest
import com.example.selfhealthy.model.dto.response.AppointmentResponse
import com.example.selfhealthy.model.entity.Appointment
import com.example.selfhealthy.repository.AppointmentRepository
import com.example.selfhealthy.repository.ClientRepository
import com.example.selfhealthy.service.utils.ClientUtils
import org.slf4j.Logger
import org.slf4j.LoggerFactory
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import org.springframework.web.server.ResponseStatusException
import java.time.LocalDateTime

@Service
class AppointmentService(
    private val clientUtils: ClientUtils,
    private val appointmentRepository: AppointmentRepository,
    private val clientRepository: ClientRepository
) {
    private val logger: Logger = LoggerFactory.getLogger(AppointmentService::class.java)

    companion object {
        private const val DEFAULT_SLOT_DURATION_HOURS = 1L
        private const val WORKDAY_START_HOUR = 9
        private const val WORKDAY_END_HOUR = 18
        private const val SLOT_DURATION = 1L
    }

    @Transactional(readOnly = true)
    fun getAllByClient(request: ClientRequest): ResponseEntity<Any> {

        val client = clientUtils.findByRequest(request, clientRepository)
            ?: throw ResponseStatusException(HttpStatus.NOT_FOUND)

        val appointments: List<Appointment> = appointmentRepository.findAllByClient(client)
        val response: List<AppointmentResponse> = appointments.map { it.toResponse() }

        return ResponseEntity(response, HttpStatus.OK)
    }

    @Transactional
    fun updateStatus(request: AppointmentRequest): ResponseEntity<Any> {

        val appointment = request.id?.let { id ->
            appointmentRepository.findById(id).orElseThrow {
                ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Appointment not found for id $id"
                )
            }
        } ?: throw ResponseStatusException(
            HttpStatus.BAD_REQUEST,
            "Appointment ID is required"
        )

        val newStatus = request.status ?: throw ResponseStatusException(
            HttpStatus.BAD_REQUEST, "Статус не может быть null"
        )

        appointment.status = newStatus
        appointment.updatedAt = LocalDateTime.now()

        val updatedAppointment = appointmentRepository.save(appointment)

        return ResponseEntity.ok(
            mapOf(
                "message" to "Статус обновлен",
                "newStatus" to updatedAppointment.status!!.name,
                "appointmentId" to updatedAppointment.id
            )
        )
    }


    @Transactional
    fun make(request: AppointmentRequest): ResponseEntity<Any> {
        val client = request.client?.let { clientRequest ->
            clientUtils.findByRequest(clientRequest, clientRepository)
        } ?: throw ResponseStatusException(HttpStatus.BAD_REQUEST, "Client data is required")

        validateTimeSlot(request.appointmentDate, request.serviceType)

        val appointment = request.toEntity(client)
        val savedAppointment = appointmentRepository.save(appointment)
        val response = savedAppointment.toResponse()

        return ResponseEntity(response, HttpStatus.CREATED)
    }

    fun validateTimeSlot(appointmentDate: LocalDateTime?, serviceType: String?) {

        val date = appointmentDate
            ?: throw ResponseStatusException(HttpStatus.BAD_REQUEST, "Appointment date is required")

        val service = serviceType
            ?: throw ResponseStatusException(HttpStatus.BAD_REQUEST, "Service type is required")


        val startTime = date
        val endTime = date.plusHours(DEFAULT_SLOT_DURATION_HOURS)

        val isSlotOccupied = appointmentRepository.hasOverlappingAppointments(
            startTime = startTime,
            endTime = endTime
        )

        if (isSlotOccupied) throw ResponseStatusException(
            HttpStatus.CONFLICT,
            "Time slot $startTime - $endTime is already occupied for service $service"
        )


    }

    fun getAvailableSlots(
        dateTime: LocalDateTime,
        serviceType: String,
        slotDurationHours: Long = SLOT_DURATION
    ): ResponseEntity<*> {

        val startOfDay = dateTime.withHour(WORKDAY_START_HOUR).withMinute(0).withSecond(0)
        val endOfDay = dateTime.withHour(WORKDAY_END_HOUR).withMinute(0).withSecond(0)

        val availableSlots = mutableListOf<LocalDateTime>()
        var currentSlot = startOfDay

        while (currentSlot.isBefore(endOfDay)) {
            val slotEnd = currentSlot.plusHours(slotDurationHours)

            val isAvailable = !appointmentRepository.existsByTimeSlotAndService(
                startTime = currentSlot,
                endTime = slotEnd,
                serviceType = serviceType
            )

            if (isAvailable) availableSlots.add(currentSlot)

            currentSlot = currentSlot.plusHours(slotDurationHours)
        }

        return ResponseEntity(availableSlots, HttpStatus.OK)
    }

}