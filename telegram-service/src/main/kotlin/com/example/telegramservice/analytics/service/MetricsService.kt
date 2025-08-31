package com.example.telegramservice.analytics.service

import com.example.telegramservice.analytics.model.entity.EventType
import com.example.telegramservice.analytics.model.entity.UserEvent
import com.example.telegramservice.analytics.repository.UserEventsRepository
import org.springframework.stereotype.Service
import java.time.LocalDateTime

@Service
class MetricsService(
    val userEventsRepository: UserEventsRepository,
) {

    fun createEvent(userName: String, eventType: EventType) {
        val userEvent = userEventsRepository.save(
            UserEvent(
                userName = userName,
                eventType = eventType,
                createdAt = LocalDateTime.now(),
            )
        )
        println("Created user event: $userEvent")
    }


    fun getFunnelMetrics(): Map<String, Any> {
        val events = userEventsRepository.findAll()

        return mapOf(
            "totalUsers" to calculateTotalUsers(events),
            "eventCounts" to calculateEventCounts(events),
            "funnelConversion" to calculateFunnelConversion(events),
            "userActivity" to calculateUserActivity(events),
            "generatedAt" to LocalDateTime.now()
        )
    }

    private fun calculateTotalUsers(events: List<UserEvent>): Int {
        return events.map { it.userName }.distinct().count()
    }

    private fun calculateEventCounts(events: List<UserEvent>): Map<String, Int> {
        return events.groupingBy { it.eventType.name }
            .eachCount()
            .toSortedMap()
    }

    private fun calculateFunnelConversion(events: List<UserEvent>): Map<String, Double> {
        val userEvents = events.groupBy { it.userName }

        val funnelStages = listOf(
            EventType.COMMAND_START,
            EventType.UPDATE_USER_AGE,
            EventType.SAVE_WISH
        )

        val conversionRates = mutableMapOf<String, Double>()
        var previousCount = userEvents.size.toDouble()

        funnelStages.forEachIndexed { index, stage ->
            val stageUsers = userEvents.count { (_, events) ->
                events.any { it.eventType == stage }
            }

            val conversionRate = if (previousCount > 0) {
                (stageUsers.toDouble() / previousCount) * 100
            } else {
                0.0
            }

            conversionRates[stage.name] = round(conversionRate * 100) / 100
            previousCount = stageUsers.toDouble()
        }

        return conversionRates
    }

    private fun calculateUserActivity(events: List<UserEvent>): Map<String, Any> {
        val userActivity = events.groupBy { it.userName }
            .mapValues { it.value.size }
            .toList()
            .sortedByDescending { it.second }

        val mostActiveUser = userActivity.firstOrNull()?.let {
            mapOf("user" to it.first, "events" to it.second)
        } ?: mapOf("user" to "No data", "events" to 0)

        val averageEvents = if (userActivity.isNotEmpty()) {
            userActivity.sumOf { it.second } / userActivity.size.toDouble()
        } else {
            0.0
        }

        return mapOf(
            "mostActiveUser" to mostActiveUser,
            "averageEventsPerUser" to averageEvents,
            "totalEvents" to events.size
        )
    }

    private fun round(value: Double): Double {
        return "%.2f".format(value).replace(',', '.').toDouble()
    }

}
