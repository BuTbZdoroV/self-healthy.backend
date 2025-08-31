package com.example.telegramservice.bot.service

import com.example.telegramservice.bot.service.handler.CommandHandler
import com.example.telegramservice.bot.service.handler.MessageHandler
import org.slf4j.LoggerFactory
import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Component
import org.telegram.telegrambots.bots.TelegramLongPollingBot
import org.telegram.telegrambots.meta.api.methods.AnswerCallbackQuery
import org.telegram.telegrambots.meta.api.objects.Update

@Component
class TelegramBot(
    @param:Value("\${bot.token}")
    private val botToken: String,
    @param:Value("\${bot.username}")
    private val botUsername: String,
    private val commandHandler: CommandHandler,
    private val messageHandler: MessageHandler,
) : TelegramLongPollingBot() {

    private val logger = LoggerFactory.getLogger(TelegramBot::class.java)

    override fun getBotToken(): String {
        return botToken
    }

    override fun getBotUsername(): String {
        return botUsername
    }


    override fun onUpdateReceived(update: Update) {
        logger.info("Получено обновление: ${update.updateId}")

        try {
            when {
                update.hasCallbackQuery() -> handleCallback(update)
                update.hasMessage() && update.message.hasText() -> handleMessage(update)
                else -> logger.warn("Необрабатываемый тип обновления: $update")
            }
        } catch (e: Exception) {
            logger.error("Ошибка обработки обновления: ${e.message}", e)
        }
    }


    private fun handleMessage(update: Update) {
        val message = update.message
        val messageText = message.text

        if (messageText.startsWith("/")) {
            commandHandler.handleMessage(update)
        } else {
            messageHandler.handleMessage(update)
        }
    }


    private fun handleCallback(update: Update) {
        val callbackQuery = update.callbackQuery
        val callbackId = callbackQuery.id

        execute(AnswerCallbackQuery().apply {
            callbackQueryId = callbackId
        })

        messageHandler.handleCallback(update)
    }
}