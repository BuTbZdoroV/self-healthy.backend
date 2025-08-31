package com.example.telegramservice.analytics.repository

import com.example.telegramservice.analytics.model.entity.FunnelMetrics
import org.springframework.data.jpa.repository.JpaRepository

interface FunnelMetricsRepository : JpaRepository<FunnelMetrics, Long> {

}