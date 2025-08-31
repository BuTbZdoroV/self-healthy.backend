package com.example.telegramservice.bot.service

import com.example.telegramservice.analytics.model.dto.request.UserEventRequest
import com.example.telegramservice.analytics.model.entity.EventType
import com.example.telegramservice.analytics.service.MetricsService
import com.example.telegramservice.bot.model.Person
import com.example.telegramservice.bot.model.UserState
import com.example.telegramservice.bot.repository.PersonRepository
import org.springframework.stereotype.Service;
import org.telegram.telegrambots.meta.api.objects.User
import java.time.LocalDateTime

@Service
class PersonService(
    private val personRepository: PersonRepository,
    private val metricsService: MetricsService
) {

    fun getOrCreate(user: User): Person {
        return personRepository.findByUserName(user.userName)?.let { person ->
            println("Обновление пользователя - ${person.userName}")
            updateExisting(person, user).also { person ->
                metricsService.createEvent(person.userName, EventType.UPDATE_USER)
            }
        } ?: run {
            println("Создание пользователя - ${user.userName}")
            create(user).also { person ->
                metricsService.createEvent(
                    userName = person.userName,
                    EventType.CREATE_USER
                )
            }
        }
    }

    fun updateExisting(person: Person, telegramUser: User): Person {
        return person.apply {
            this.userName = telegramUser.userName
            this.firstName = telegramUser.firstName
            this.lastName = telegramUser.lastName ?: this.lastName
            this.updatedAt = LocalDateTime.now()
        }
    }

    fun create(telegramUser: User): Person {
        return personRepository.save(
            Person(
                userName = telegramUser.userName,
                firstName = telegramUser.firstName,
                lastName = telegramUser.lastName ?: "",
                updatedAt = LocalDateTime.now(),
                createdAt = LocalDateTime.now(),
                userState = UserState.START
            )
        )
    }

    fun updateAge(telegramUser: User, age: Int): Person {
        return getOrCreate(telegramUser).apply {
            this.age = age
            this.updatedAt = LocalDateTime.now()
        }.run {
            personRepository.save(this)
        }.also { person ->
            metricsService.createEvent(person.userName, EventType.UPDATE_USER_AGE)
        }
    }

    fun saveWish(telegramUser: User, wishType: String) {
        println("Желание типо сохранено, ${telegramUser.userName}, wishType: $wishType")
        //TODO
        metricsService.createEvent(telegramUser.userName, eventType = EventType.SAVE_WISH)
    }
}
