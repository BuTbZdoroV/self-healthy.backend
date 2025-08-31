package com.example.telegramservice.bot.service

import com.example.telegramservice.bot.service.util.keyboard.KeyboardMaker
import org.springframework.context.annotation.Lazy
import org.springframework.stereotype.Service;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage
import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboard

@Service
class MessageService(
    @param:Lazy private val telegramBot: TelegramBot,
    private val keyboardMaker: KeyboardMaker
) {
    fun sendWelcomeMessage(chatId: Long) {
        val message = SendMessage().apply {
            this.chatId = chatId.toString()
            text = """
                Привет, я Мага! 🔮
                Я могу предсказывать будущее, гадать и исполнять желания!
                
                Выбери действие из меню ниже 👇
            """.trimIndent()
            replyMarkup = keyboardMaker.getMainMenuKeyboard()
            parseMode = "HTML"
        }

        telegramBot.execute(message)

    }

    fun askForAge(chatId: Long) {
        val message = SendMessage().apply {
            this.chatId = chatId.toString()
            text = "🔢 Напиши свой возраст цифрами:"
            replyMarkup = keyboardMaker.removeKeyboard()
        }

        telegramBot.execute(message)
    }

    fun sendMagicOptions(chatId: Long) {
        val message = SendMessage().apply {
            this.chatId = chatId.toString()
            text = "✨ Выбери магическое действие:"
            replyMarkup = keyboardMaker.getMagicOptionsKeyboard()
        }

        telegramBot.execute(message)

    }

    fun sendHelpMessage(chatId: Long) {
        val message = SendMessage().apply {
            this.chatId = chatId.toString()
            text = """
                <b>📖 Помощь по боту Мага</b>
                
                <b>Основные команды:</b>
                /start - Начать работу
                /help - Показать помощь
                /magic - Магическое меню
                
                <b>Возможности:</b>
                • 🔮 Предсказания будущего
                • 💫 Гороскопы и гадания
                • 🌟 Исполнение желаний
                • 🎯 Угадывание возраста
                
                Выбери действие из меню или используй команды!
            """.trimIndent()
            parseMode = "HTML"
            replyMarkup = keyboardMaker.getMainMenuKeyboard()
        }

        telegramBot.execute(message)

    }

    fun sendCustomMessage(chatId: Long, text: String, keyboard: ReplyKeyboard? = null) {
        val message = SendMessage().apply {
            this.chatId = chatId.toString()
            this.text = text
            keyboard?.let { this.replyMarkup = it }
        }

        telegramBot.execute(message)
    }

    fun sendAgeConfirmation(chatId: Long, age: Int) {
        val message = SendMessage().apply {
            this.chatId = chatId.toString()
            text = "Тебе действительно $age лет? 🤔"
            replyMarkup = keyboardMaker.getAgeConfirmationKeyboard()
        }

        telegramBot.execute(message)
    }

    fun sendWishOptions(chatId: Long) {
        val message = SendMessage().apply {
            this.chatId = chatId.toString()
            text = "✨ Выбери категорию для пожелания:"
            replyMarkup = keyboardMaker.getWishOptionsKeyboard()
        }

        telegramBot.execute(message)
    }


}
