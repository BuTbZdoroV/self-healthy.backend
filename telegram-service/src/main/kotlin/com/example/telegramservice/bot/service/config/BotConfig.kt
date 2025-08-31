package com.example.telegramservice.bot.service.config

import com.example.telegramservice.bot.service.TelegramBot
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.telegram.telegrambots.meta.TelegramBotsApi;
import org.telegram.telegrambots.updatesreceivers.DefaultBotSession;

@Configuration
class BotConfig(
) {

    @Bean
    fun telegramBotsApi(telegramBot: TelegramBot): TelegramBotsApi {
        val botsApi = TelegramBotsApi(DefaultBotSession::class.java)
        botsApi.registerBot(telegramBot)

        return botsApi
    }



}