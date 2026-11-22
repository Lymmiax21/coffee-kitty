package de.seuhd.campuscoffee.domain.ports.api

import de.seuhd.campuscoffee.domain.exceptions.NotFoundException
import de.seuhd.campuscoffee.domain.exceptions.ValidationException
import de.seuhd.campuscoffee.domain.model.Balance
import java.util.UUID

/**
 * API port for the balances. The controllers call it to read a user's balance and to record an expense.
 */
interface BalanceService {
    /**
     * Returns the balance of the user with [userId].
     *
     * @param userId
     * @throws NotFoundException if no user has [userId]
     */
    fun getByUserId(userId: UUID): Balance

    /**
     * Adds an expense of [amountInCents] to the balance of the user with [userId] and returns the updated balance.
     * The amount must be between 1 (0,01 euro) and 100000 (1000 euro).
     *
     * @param userId
     * @param amountInCents
     * @throws ValidationException if [amountInCents] is outside this range
     * @throws NotFoundException if no user has [userId]
     */
    fun recordExpense(
        userId: UUID,
        amountInCents: Long
    ): Balance
}
