package com.example.selfhealthy.repository

import com.example.selfhealthy.model.entity.Appointment
import com.example.selfhealthy.model.entity.Client
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import java.time.LocalDateTime

interface AppointmentRepository : JpaRepository<Appointment, Long> {
    fun findByClientId(clientId: Long): Appointment?

    fun findAllByClientId(clientId: Long): List<Appointment>
    fun findAllByClient(client: Client): List<Appointment>

    @Query("""
        SELECT COUNT(a) > 0 
        FROM Appointment a 
        WHERE a.appointmentDate >= :startTime 
        AND a.appointmentDate < :endTime
        AND a.serviceType = :serviceType
    """)
    fun existsByTimeSlotAndService(
        @Param("startTime") startTime: LocalDateTime,
        @Param("endTime") endTime: LocalDateTime,
        @Param("serviceType") serviceType: String
    ): Boolean

    @Query("""
    SELECT COUNT(a) > 0 
    FROM Appointment a 
    WHERE (a.appointmentDate BETWEEN :startTime AND :endTime)
    OR (:startTime BETWEEN a.appointmentDate AND (a.appointmentDate + 1 HOUR))
""")
    fun hasOverlappingAppointments(
        @Param("startTime") startTime: LocalDateTime,
        @Param("endTime") endTime: LocalDateTime
    ): Boolean
}