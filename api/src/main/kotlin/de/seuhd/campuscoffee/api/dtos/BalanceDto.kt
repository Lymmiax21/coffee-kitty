package de.seuhd.campuscoffee.api.dtos

/**
 * Response body of both endpoints under `/api/users/{userId}/balance`, with the [loginName] of the user and the
 * balance [amountInCents]. The class does not implement [Dto], because it has no id.
 */
data class BalanceDto(
    val loginName: String,
    val amountInCents: Long
)
