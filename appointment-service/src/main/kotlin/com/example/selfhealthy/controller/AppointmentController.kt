package com.example.selfhealthy.controller

import com.example.selfhealthy.model.dto.request.AppointmentRequest
import com.example.selfhealthy.model.dto.request.ClientRequest
import com.example.selfhealthy.model.dto.response.AppointmentResponse
import com.example.selfhealthy.service.AppointmentService

import lombok.RequiredArgsConstructor
import org.springframework.format.annotation.DateTimeFormat
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PatchMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import java.time.LocalDateTime

@RestController
@RequestMapping("/api/v1/appointments")
class AppointmentController(val appointmentService: AppointmentService) {


    @GetMapping("/getAllByClient")
    fun getAllByClient(
        @RequestParam(required = false) id: Long?,
        @RequestParam(required = false) email: String?
    ): ResponseEntity<Any> {
        return appointmentService.getAllByClient(ClientRequest(id, email))
    }

    @GetMapping("/available-slots")
    fun getAvailableSlots(
        @RequestParam date: LocalDateTime,
        @RequestParam serviceType: String
    ): ResponseEntity<*> {
        return appointmentService.getAvailableSlots(date, serviceType)
    }

    @PostMapping("/make")
    fun make(@RequestBody request: AppointmentRequest): ResponseEntity<Any> {
        return appointmentService.make(request)
    }

    @PatchMapping("/updateStatus")
    fun updateStatus(@RequestBody request: AppointmentRequest): ResponseEntity<Any> {
        return appointmentService.updateStatus(request)
    }

}