package com.example.telegramservice.bot.repository

import com.example.telegramservice.bot.model.Person
import org.springframework.data.jpa.repository.JpaRepository

interface PersonRepository : JpaRepository<Person, Long> {
    fun findByUserName(username: String): Person?

}