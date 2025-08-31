package com.example.telegramservice.bot.service.handler

import com.example.telegramservice.analytics.model.entity.EventType
import com.example.telegramservice.analytics.service.MetricsService
import com.example.telegramservice.bot.service.MessageService
import com.example.telegramservice.bot.service.PersonService
import org.springframework.stereotype.Service
import org.telegram.telegrambots.meta.api.objects.Update
import org.telegram.telegrambots.meta.api.objects.User
import java.util.Locale.getDefault

@Service
class CommandHandler(
    private val personService: PersonService,
    private val messageService: MessageService,
    private val metricsService: MetricsService
) : Handler {

    override fun handleMessage(update: Update) {
        val message = update.message
        val chatId = message.chatId
        val user = message.from

        when (val command = message.text.lowercase(getDefault())) {
            "/start" -> handleStartCommand(chatId, user)
            "/help" -> handleHelpCommand(chatId, user)
            "/magic" -> handleMagicCommand(chatId, user)
            "/age" -> handleAgeCommand(chatId, user)
            "/wish" -> handleWishCommand(chatId, user)
            else -> handleUnknownCommand(chatId, user)
        }
    }
    private fun handleStartCommand(chatId: Long, user: User) {
        personService.getOrCreate(user)
        messageService.sendWelcomeMessage(chatId)
        metricsService.createEvent(user.userName, eventType = EventType.COMMAND_START)
    }

    private fun handleHelpCommand(chatId: Long, user: User) {
        messageService.sendHelpMessage(chatId)
        metricsService.createEvent(user.userName, eventType = EventType.COMMAND_HELP)
    }

    private fun handleMagicCommand(chatId: Long, user: User) {
        messageService.sendMagicOptions(chatId)
        metricsService.createEvent(user.userName, eventType = EventType.COMMAND_MAGIC)
    }

    private fun handleAgeCommand(chatId: Long, user: User) {
        personService.getOrCreate(user)
        messageService.askForAge(chatId)
        metricsService.createEvent(user.userName, eventType = EventType.COMMAND_AGE)
    }

    private fun handleWishCommand(chatId: Long, user: User) {
        messageService.sendWishOptions(chatId)
        metricsService.createEvent(user.userName, eventType = EventType.COMMAND_WISH)
    }

    private fun handleUnknownCommand(chatId: Long, user: User) {
        messageService.sendCustomMessage(chatId, "Неизвестная команда. Используй /help для списка команд.")
        metricsService.createEvent(user.userName, eventType = EventType.COMMAND_UNKNOWN)
    }


}