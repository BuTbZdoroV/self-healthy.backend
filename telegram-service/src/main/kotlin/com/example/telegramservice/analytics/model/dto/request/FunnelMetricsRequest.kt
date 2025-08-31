package com.example.telegramservice.analytics.model.dto.request

data class FunnelMetricsRequest(
    val totalUsers: Int,
    val completionRate: Double,
    val stageConversions: Map<String, Double>,
    val dropOffPoints: Map<String, Int>,
    val averageTimePerStage: Map<String, Long>
)
