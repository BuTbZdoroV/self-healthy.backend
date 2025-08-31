package com.example.selfhealthy.service.utils

import com.example.selfhealthy.model.dto.request.ClientRequest
import com.example.selfhealthy.model.dto.response.ClientResponse
import com.example.selfhealthy.model.entity.Client
import com.example.selfhealthy.repository.ClientRepository
import org.slf4j.Logger
import org.slf4j.LoggerFactory
import org.springframework.http.ResponseEntity
import org.springframework.stereotype.Component
import java.util.Optional

@Component
class ClientUtils {


    fun findByRequest(request: ClientRequest, repository: ClientRepository): Client? {
        request.id?.let { id ->
            repository.findById(id).let {
                return it.get()
            }
        }

        request.email?.let { email ->
            repository.findByEmail(email)?.let {
                return it
            }
        }

        return null
    }

}