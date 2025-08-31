package com.example.telegramservice.bot.service.handler

import com.example.telegramservice.bot.service.MessageService
import com.example.telegramservice.bot.service.PersonService
import com.example.telegramservice.bot.service.util.keyboard.KeyboardMaker
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service
import org.telegram.telegrambots.meta.api.objects.Update
import org.telegram.telegrambots.meta.api.objects.User

@Service
class MessageHandler (
    private val personService: PersonService,
    private val messageService: MessageService,
    private val keyboardMaker: KeyboardMaker
) : Handler {

    private val logger = LoggerFactory.getLogger(MessageHandler::class.java)

    override fun handleMessage(update: Update) {
        val messageText = update.message.text
        val chatId = update.message.chatId
        val user = update.message.from

        when {
            messageText.equals("🎯 Угадать возраст", ignoreCase = true) -> handleAgeRequest(chatId, user)
            messageText.equals("✨ Магия", ignoreCase = true) -> handleMagicRequest(chatId)
            messageText.equals("❓ Помощь", ignoreCase = true) -> messageService.sendHelpMessage(chatId)
            messageText.equals("🌟 Загадать желание", ignoreCase = true) -> handleWishRequest(chatId)
            messageText.matches(Regex("\\d+")) -> handleAgeInput(chatId, messageText.toInt(), user)
            else -> handleUnknownMessage(chatId)
        }

    }

    fun handleCallback(update: Update) {
        val callbackData = update.callbackQuery.data
        val chatId = update.callbackQuery.message.chatId
        val messageId = update.callbackQuery.message.messageId
        val user = update.callbackQuery.from

        logger.info("Получен callback: $callbackData от пользователя: ${user.userName}")

        when {
            callbackData.startsWith("age_confirm_") -> handleAgeConfirmation(chatId, callbackData, user)
            callbackData.startsWith("magic_") -> handleMagicCallback(chatId, callbackData)
            callbackData.startsWith("wish_") -> handleWishCallback(chatId, callbackData, user)
            callbackData.startsWith("settings_") -> handleSettingsCallback(chatId, callbackData)
            callbackData == "main_menu" -> messageService.sendWelcomeMessage(chatId)
            else -> handleUnknownCallback(chatId)
        }
    }

    private fun handleAgeRequest(chatId: Long, user: User) {
        personService.getOrCreate(user)
        messageService.askForAge(chatId)
    }

    private fun handleMagicRequest(chatId: Long) {
        messageService.sendMagicOptions(chatId)
    }

    private fun handleWishRequest(chatId: Long) {
        messageService.sendWishOptions(chatId)
    }

    private fun handleAgeInput(chatId: Long, age: Int, user: User) {
        personService.updateAge(user, age)
        messageService.sendAgeConfirmation(chatId, age)
    }

    private fun handleAgeConfirmation(chatId: Long, callbackData: String, user: User) {
        when (callbackData) {
            "age_confirm_yes" -> {
                messageService.sendCustomMessage(chatId, "🎉 Отлично! Тебе действительно 18 лет! Теперь загадай желание 🌟")
                messageService.sendWishOptions(chatId)
            }
            "age_confirm_no" -> {
                messageService.sendCustomMessage(chatId, "😊 Попробуй еще раз! Напиши свой возраст цифрами:")
            }
            "age_retry" -> {
                messageService.askForAge(chatId)
            }
        }
    }

    private fun handleMagicCallback(chatId: Long, callbackData: String) {
        val response = when (callbackData) {
            "magic_future" -> "🔮 Твое будущее прекрасно! Ждут великие дела и счастливые моменты!"
            "magic_prediction" -> "💫 Мое предсказание: тебя ждет неожиданная встреча, которая изменит всё!"
            "magic_wish" -> "⭐ Загадай желание от чистого сердца, и оно обязательно сбудется!"
            "magic_horoscope" -> "📊 По звездам вижу: сегодня твой счастливый день!"
            "magic_help" -> "❓ Магия помогает в важных решениях. Доверься интуиции!"
            else -> "✨ Магия всегда с тобой!"
        }

        messageService.sendCustomMessage(chatId, response, keyboardMaker.getMagicOptionsKeyboard())
    }

    private fun handleWishCallback(chatId: Long, callbackData: String, user: User) {
        val wishType = when (callbackData) {
            "wish_love" -> "любви"
            "wish_career" -> "карьеры"
            "wish_health" -> "здоровья"
            "wish_study" -> "учебы"
            "wish_wealth" -> "богатства"
            "wish_luck" -> "удачи"
            else -> "счастья"
        }

        if (callbackData == "wish_skip") {
            messageService.sendCustomMessage(chatId, "Хорошо, вернемся к магии! ✨", keyboardMaker.getMagicOptionsKeyboard())
        } else {
            personService.saveWish(user, wishType)
            messageService.sendCustomMessage(chatId, "✨ Твое пожелание $wishType записано в магическую книгу! Оно обязательно сбудется! 💫")
        }
    }

    private fun handleSettingsCallback(chatId: Long, callbackData: String) {
        // Обработка настроек
        messageService.sendCustomMessage(chatId, "⚙️ Настройки обновлены!")
    }

    private fun handleUnknownMessage(chatId: Long) {
        messageService.sendCustomMessage(chatId, "Извини, я не понимаю эту команду. Используй меню или /help для справки.")
    }

    private fun handleUnknownCallback(chatId: Long) {
        messageService.sendCustomMessage(chatId, "Неизвестная команда. Попробуй еще раз!")
    }

}