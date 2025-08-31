package com.example.selfhealthy.model.entity

import jakarta.persistence.*
import lombok.Builder
import java.time.LocalDateTime

@Entity
class Appointment(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    var appointmentDate: LocalDateTime? = null,
    var serviceType: String? = null,
    var notes: String? = null,
    val createdAt: LocalDateTime? = LocalDateTime.now(),
    var updatedAt: LocalDateTime? = LocalDateTime.now(),
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    var status: AppointmentStatus? = AppointmentStatus.SCHEDULED,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "client_id", nullable = false)
    val client: Client? = null
)

enum class AppointmentStatus {
    SCHEDULED,    // Запланирован
    IN_PROGRESS,  // Прием начат
    COMPLETED,    // Прием завершен
    CANCELLED,    // Отменен
    NO_SHOW       // Клиент не пришел
}