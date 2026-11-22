package de.seuhd.campuscoffee.domain.implementation

import de.seuhd.campuscoffee.domain.exceptions.ValidationException
import de.seuhd.campuscoffee.domain.model.Balance
import de.seuhd.campuscoffee.domain.ports.api.BalanceService
import de.seuhd.campuscoffee.domain.ports.data.BalanceDataService
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.util.UUID

/**
 * Domain implementation of [BalanceService]. [recordExpense] validates the amount, then loads and locks the balance
 * of the user and stores a copy with the raised amount, all in one transaction.
 */
@Service
class BalanceServiceImpl(
    private val balanceDataService: BalanceDataService
) : BalanceService {
    override fun getByUserId(userId: UUID): Balance = balanceDataService.getByUserId(userId)

    @Transactional
    override fun recordExpense(
        userId: UUID,
        amountInCents: Long
    ): Balance {
        if (amountInCents !in MIN_EXPENSE_IN_CENTS..MAX_EXPENSE_IN_CENTS) {
            throw ValidationException("The expense must be between 0.01 and 1000.00 euros.")
        }
        val current = balanceDataService.getByUserIdForUpdate(userId)
        return balanceDataService.upsert(current.copy(amountInCents = current.amountInCents + amountInCents))
    }

    companion object {
        const val MIN_EXPENSE_IN_CENTS = 1L
        const val MAX_EXPENSE_IN_CENTS = 100_000L
    }
}
