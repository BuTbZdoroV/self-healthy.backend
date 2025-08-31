package com.example.selfhealthy.service

import com.example.selfhealthy.model.dto.mapper.toEntity
import com.example.selfhealthy.model.dto.mapper.toResponse
import com.example.selfhealthy.model.dto.request.ClientRequest
import com.example.selfhealthy.model.dto.response.ClientResponse
import com.example.selfhealthy.model.entity.Client
import com.example.selfhealthy.repository.ClientRepository
import com.example.selfhealthy.service.utils.ClientUtils
import com.example.selfhealthy.service.utils.Validator
import com.example.selfhealthy.service.utils.Validator.validateEmail
import com.example.selfhealthy.service.utils.Validator.validatePhone
import org.slf4j.Logger
import org.slf4j.LoggerFactory
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.stereotype.Service
import org.springframework.web.server.ResponseStatusException
import java.time.LocalDateTime

@Service
class ClientService(
    private val clientRepository: ClientRepository,
    private val clientUtils: ClientUtils
) {

    private val logger: Logger = LoggerFactory.getLogger(ClientService::class.java)

    fun add(request: ClientRequest): ResponseEntity<Any> {

        val email = validateEmail(request.email)
        val phone = validatePhone(request.phone)

        if (clientRepository.existsByEmail(email)) throw ResponseStatusException(
            HttpStatus.CONFLICT,
            "Email already exists"
        )


        if (clientRepository.existsByPhone(phone)) throw ResponseStatusException(
            HttpStatus.CONFLICT,
            "Phone already exists"
        )

        val list: MutableList<String> = mutableListOf(email, phone)

        list.add("")

        val client = request.toEntity()
        val savedClient = clientRepository.save(client);
        val response = savedClient.toResponse()

        logger.info("Added new client $response")

        return ResponseEntity(response, HttpStatus.CREATED)
    }

    fun get(request: ClientRequest): ResponseEntity<Any> {

        val client: Client = clientUtils.findByRequest(request, clientRepository) ?: throw ResponseStatusException(
            HttpStatus.NOT_FOUND,
            "Client not found"
        );

        val response = client.toResponse()
        logger.info("Retrieved new client $response")

        return ResponseEntity(response, HttpStatus.OK)
    }
}