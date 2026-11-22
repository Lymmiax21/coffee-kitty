package de.seuhd.campuscoffee.domain.model

import java.time.LocalDateTime
import java.util.UUID

/**
 * Domain model of a balance, which holds the balance of one [user] in cents. Each user has exactly one balance,
 * which `UserService.create` creates together with the user at zero. Instances are immutable. Recording an expense
 * stores a copy with the raised [amountInCents].
 */
data class Balance(
    override val id: UUID? = null,
    val createdAt: LocalDateTime? = null,
    val updatedAt: LocalDateTime? = null,
    val user: User,
    val amountInCents: Long
) : DomainModel<UUID>
