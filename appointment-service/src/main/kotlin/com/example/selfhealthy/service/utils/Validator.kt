package com.example.selfhealthy.service.utils

import org.springframework.http.HttpStatus
import org.springframework.web.server.ResponseStatusException
import java.util.regex.Pattern

object Validator {

    private const val EMAIL_PATTERN = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$"
    private const val PHONE_PATTERN = "^\\+?[1-9]\\d{1,14}$"
    private val emailRegex = Pattern.compile(EMAIL_PATTERN).toRegex()
    private val phoneRegex = Pattern.compile(PHONE_PATTERN).toRegex()

    fun validateEmail(email: String?): String {
        return when {
            email.isNullOrEmpty() -> throw ResponseStatusException(HttpStatus.BAD_REQUEST, "Email is Empty")
            !emailRegex.matches(email) -> throw ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Invalid email: $email"
            )

            else -> email
        }
    }

    fun validatePhone(phone: String?) : String {
        return when {
            phone.isNullOrEmpty() ->
                throw ResponseStatusException(HttpStatus.BAD_REQUEST, "Phone is Empty")

            !phoneRegex.matches(phone.replace("[\\s\\-\\(\\)]".toRegex(), "")) ->
                throw ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid phone: $phone")

            else -> phone
        }
    }

}