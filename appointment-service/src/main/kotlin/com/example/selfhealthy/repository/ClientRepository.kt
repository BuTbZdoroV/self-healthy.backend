package com.example.selfhealthy.repository

import com.example.selfhealthy.model.entity.Client
import org.springframework.data.jpa.repository.JpaRepository

interface ClientRepository : JpaRepository<Client, Long> {

    fun findByFirstname(firstName: String): Client?
    fun findByEmail(email: String): Client?
    fun existsByEmail(email: String): Boolean
    fun existsByPhone(phone: String): Boolean
}