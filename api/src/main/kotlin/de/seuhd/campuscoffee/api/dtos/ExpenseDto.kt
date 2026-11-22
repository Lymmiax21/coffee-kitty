package de.seuhd.campuscoffee.api.dtos

import jakarta.validation.constraints.NotNull

/**
 * Request body of `POST /api/users/{userId}/balance`, which records an expense of [amountInCents] cents. The domain
 * accepts amounts from 1 (0.01 euro) to 100000 (1000 euro) and rejects any other amount with a `ValidationException`
 * (400). Bean Validation rejects a body without an amount.
 */
data class ExpenseDto(
    @field:NotNull
    val amountInCents: Long?
)
