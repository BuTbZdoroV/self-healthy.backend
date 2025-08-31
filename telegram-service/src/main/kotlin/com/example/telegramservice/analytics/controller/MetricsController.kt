package com.example.telegramservice.analytics.controller

import com.example.telegramservice.analytics.service.MetricsService
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/v1/analytics")
class MetricsController(
    private val metricsService: MetricsService
) {

    @GetMapping("/metrics")
    fun getMetrics(): Map<String, Any> {
        return metricsService.getFunnelMetrics()
    }

    @GetMapping("/metrics/pretty")
    fun getPrettyMetrics(): String {
        val metrics = metricsService.getFunnelMetrics()
        return formatPrettyReport(metrics).also { println(it) }
    }

    private fun formatPrettyReport(metrics: Map<String, Any>): String {
        val totalUsers = metrics["totalUsers"] as Int
        val eventCounts = metrics["eventCounts"] as Map<String, Int>
        val funnelConversion = metrics["funnelConversion"] as Map<String, Double>
        val userActivity = metrics["userActivity"] as Map<String, Any>

        return """
            📊 Analytics Report
            ====================
            
            👥 Users:
            • Total Users: $totalUsers
            
            📈 Event Counts:
            ${eventCounts.entries.joinToString("\n") { "• ${it.key}: ${it.value}" }}
            
            🎯 Funnel Conversion:
            ${funnelConversion.entries.joinToString("\n") { "• ${it.key}: ${it.value}%" }}
            
            ⚡ User Activity:
            • Most Active: ${userActivity["mostActiveUser"]}
            • Avg Events/User: ${userActivity["averageEventsPerUser"]}
            • Total Events: ${userActivity["totalEvents"]}
            
            ⏰ Generated at: ${metrics["generatedAt"]}
            ====================
        """.trimIndent()
    }


}