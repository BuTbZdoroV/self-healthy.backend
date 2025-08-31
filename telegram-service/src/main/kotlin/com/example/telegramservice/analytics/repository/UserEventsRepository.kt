package com.example.telegramservice.analytics.repository

import com.example.telegramservice.analytics.model.entity.UserEvent
import org.springframework.data.jpa.repository.JpaRepository

interface UserEventsRepository : JpaRepository<UserEvent, Long> {

    fun findAllByUserName(userName: String): List<UserEvent>

}