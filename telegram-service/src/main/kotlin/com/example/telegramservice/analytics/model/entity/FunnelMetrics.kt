package com.example.telegramservice.analytics.model.entity

import jakarta.persistence.CollectionTable
import jakarta.persistence.Column
import jakarta.persistence.ElementCollection
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.MapKeyColumn
import jakarta.persistence.Table
import java.time.LocalDateTime

@Entity
@Table(name = "funnel_metrics")
data class FunnelMetrics(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    @Column(name = "total_users")
    val totalUsers: Int,

    @Column(name = "completion_rate")
    val completionRate: Double,

    @Column(name = "calculated_at")
    val calculatedAt: LocalDateTime = LocalDateTime.now(),


    @ElementCollection
    @CollectionTable(
        name = "funnel_stage_conversions",
        joinColumns = [JoinColumn(name = "metrics_id")]
    )
    @MapKeyColumn(name = "stage_name")
    @Column(name = "conversion_rate")
    val stageConversions: Map<String, Double> = mutableMapOf(),

    @ElementCollection
    @CollectionTable(
        name = "funnel_drop_off_points",
        joinColumns = [JoinColumn(name = "metrics_id")]
    )
    @MapKeyColumn(name = "stage_name")
    @Column(name = "drop_off_count")
    val dropOffPoints: Map<String, Int> = mutableMapOf(),

    @ElementCollection
    @CollectionTable(
        name = "funnel_avg_times",
        joinColumns = [JoinColumn(name = "metrics_id")]
    )
    @MapKeyColumn(name = "stage_name")
    @Column(name = "avg_time_ms")
    val averageTimePerStage: Map<String, Long> = mutableMapOf()
) {
    fun getConversionForStage(stage: String): Double {
        return stageConversions[stage] ?: 0.0
    }

    fun getDropOffCount(stage: String): Int {
        return dropOffPoints[stage] ?: 0
    }
}