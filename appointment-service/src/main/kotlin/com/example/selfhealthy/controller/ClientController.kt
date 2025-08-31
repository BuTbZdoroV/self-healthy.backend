package com.example.selfhealthy.controller

import com.example.selfhealthy.model.dto.request.ClientRequest
import com.example.selfhealthy.service.ClientService
import jakarta.validation.Valid
import lombok.RequiredArgsConstructor
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/v1/clients")
@RequiredArgsConstructor
class ClientController(val clientService: ClientService) {

    @GetMapping("/get")
    fun get(
        @RequestParam(required = false) id: Long?,
        @RequestParam(required = false) email: String?
    ): ResponseEntity<Any> {
        return clientService.get(ClientRequest(id = id, email = email))
    }

    @PostMapping("/add")
    fun add(@RequestBody request: ClientRequest): ResponseEntity<Any> {
        return clientService.add(request)
    }


}