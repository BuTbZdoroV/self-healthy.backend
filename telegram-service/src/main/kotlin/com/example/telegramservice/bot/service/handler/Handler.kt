package com.example.telegramservice.bot.service.handler

import org.telegram.telegrambots.meta.api.objects.Update

interface Handler {

    fun handleMessage(update: Update)

}