package com.example.telegramservice.bot.service.util.keyboard

import org.springframework.stereotype.Component
import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboard
import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboardMarkup
import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboardRemove
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardRow
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardButton

@Component
class KeyboardMaker() {

    fun getMainMenuKeyboard(): ReplyKeyboardMarkup {
        val rows = mutableListOf<KeyboardRow>().apply {
            add(KeyboardRow().apply {
                add(KeyboardRow().apply {
                    add("🎯 Угадать возраст")
                    add("❓ Помощь")
                })
                add(KeyboardRow().apply {
                    add("✨ Магия")
                    add("⭐ Избранное")
                })
            })
        }

        return ReplyKeyboardMarkup().apply {
            keyboard = rows
            resizeKeyboard = true
            oneTimeKeyboard = false
            selective = true
        }
    }

    fun getMagicMenuKeyboard(): ReplyKeyboardMarkup {
        val rows = mutableListOf<KeyboardRow>().apply {
            add(KeyboardRow().apply {
                add("🔮 Предсказание")
                add("💫 Гороскоп")
            })
            add(KeyboardRow().apply {
                add("🌟 Загадать желание")
                add("📜 Гадание")
            })
            add(KeyboardRow().apply {
                add("🏠 Главное меню")
            })
        }

        return ReplyKeyboardMarkup().apply {
            keyboard = rows
            resizeKeyboard = true
            oneTimeKeyboard = false
        }
    }

    fun getMagicOptionsKeyboard(): InlineKeyboardMarkup {
        val rows = mutableListOf<List<InlineKeyboardButton>>().apply {
            add(listOf(
                createInlineButton("🔮 Узнать будущее", "magic_future"),
                createInlineButton("💫 Предсказание", "magic_prediction")
            ))
            add(listOf(
                createInlineButton("⭐ Пожелание", "magic_wish"),
                createInlineButton("📊 Гороскоп", "magic_horoscope")
            ))
            add(listOf(
                createInlineButton("❓ Помощь по магии", "magic_help"),
                createInlineButton("🏠 В главное меню", "main_menu")
            ))
        }

        return InlineKeyboardMarkup().apply {
            keyboard = rows
        }
    }

    fun getWishOptionsKeyboard(): InlineKeyboardMarkup {
        val rows = mutableListOf<List<InlineKeyboardButton>>().apply {
            add(listOf(
                createInlineButton("💖 Любовь", "wish_love"),
                createInlineButton("💼 Карьера", "wish_career")
            ))
            add(listOf(
                createInlineButton("🏥 Здоровье", "wish_health"),
                createInlineButton("🎓 Учеба", "wish_study")
            ))
            add(listOf(
                createInlineButton("💰 Богатство", "wish_wealth"),
                createInlineButton("✨ Удача", "wish_luck")
            ))
            add(listOf(
                createInlineButton("⏭️ Пропустить", "wish_skip"),
                createInlineButton("🏠 Главное меню", "main_menu")
            ))
        }

        return InlineKeyboardMarkup().apply {
            keyboard = rows
        }
    }

    fun getYesNoKeyboard(): InlineKeyboardMarkup {
        val rows = mutableListOf<List<InlineKeyboardButton>>().apply {
            add(listOf(
                createInlineButton("Да ✅", "yes"),
                createInlineButton("Нет ❌", "no")
            ))
        }

        return InlineKeyboardMarkup().apply {
            keyboard = rows
        }
    }

    fun getSettingsKeyboard(): InlineKeyboardMarkup {
        val rows = mutableListOf<List<InlineKeyboardButton>>().apply {
            add(listOf(
                createInlineButton("🔔 Уведомления", "settings_notifications"),
                createInlineButton("🌙 Ночной режим", "settings_night_mode")
            ))
            add(listOf(
                createInlineButton("🗣️ Язык", "settings_language"),
                createInlineButton("🎨 Тема", "settings_theme")
            ))
            add(listOf(
                createInlineButton("↩️ Назад", "back_to_main"),
                createInlineButton("✅ Готово", "settings_done")
            ))
        }

        return InlineKeyboardMarkup().apply {
            keyboard = rows
        }
    }

    fun removeKeyboard(): ReplyKeyboard {
        return ReplyKeyboardRemove().apply {
            removeKeyboard = true
            selective = true
        }
    }

    fun getQuickActionsKeyboard(): ReplyKeyboardMarkup {
        val rows = mutableListOf<KeyboardRow>().apply {
            add(KeyboardRow().apply {
                add("🎲 Случайное число")
                add("🎯 Шар судьбы")
            })
            add(KeyboardRow().apply {
                add("📅 Дата и время")
                add("🌤️ Погода")
            })
            add(KeyboardRow().apply {
                add("🔮 Магия")
                add("⚙️ Настройки")
            })
        }

        return ReplyKeyboardMarkup().apply {
            keyboard = rows
            resizeKeyboard = true
            oneTimeKeyboard = true
        }
    }

    fun getAgeConfirmationKeyboard(): InlineKeyboardMarkup {
        val rows = mutableListOf<List<InlineKeyboardButton>>().apply {
            add(listOf(InlineKeyboardButton().apply {
                text = "Да, верно! ✅"
                callbackData = "age_confirm_yes"
            }, InlineKeyboardButton().apply {
                text = "Нет ❌"
                callbackData = "age_confirm_no"
            }))

            add(listOf(InlineKeyboardButton().apply {
                text = "\uD83D\uDD04 Попробовать снова"
                callbackData = "age_retry"
            }))
        }

        return InlineKeyboardMarkup().apply {
            keyboard = rows
        }
    }

    // Дополнительные методы для вашего сценария:
    fun getWelcomeKeyboard(): ReplyKeyboardMarkup {
        val keyboard = ReplyKeyboardMarkup()
        keyboard.resizeKeyboard = true
        keyboard.oneTimeKeyboard = true

        val rows = mutableListOf<KeyboardRow>()

        val row1 = KeyboardRow()
        row1.add("Начать магию ✨")

        rows.add(row1)
        keyboard.keyboard = rows

        return keyboard
    }

    fun getWishKeyboard(): ReplyKeyboardMarkup {
        val keyboard = ReplyKeyboardMarkup()
        keyboard.resizeKeyboard = true
        keyboard.oneTimeKeyboard = false

        val rows = mutableListOf<KeyboardRow>()

        val row1 = KeyboardRow()
        row1.add("Загадать желание 🌟")
        row1.add("Пропустить ⏭️")

        rows.add(row1)
        keyboard.keyboard = rows

        return keyboard
    }

    private fun createInlineButton(text: String, callbackData: String): InlineKeyboardButton {
        return InlineKeyboardButton().apply { this.text = text; this.callbackData = callbackData }
    }
}