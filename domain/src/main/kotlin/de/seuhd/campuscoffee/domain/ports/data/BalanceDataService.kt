package de.seuhd.campuscoffee.domain.ports.data

import de.seuhd.campuscoffee.domain.exceptions.NotFoundException
import de.seuhd.campuscoffee.domain.model.Balance
import java.util.UUID

/**
 * Data port for the balances, with two lookups by user in addition to the operations of [CrudDataService].
 */
interface BalanceDataService : CrudDataService<Balance, UUID> {
    /**@param userId
     * @throws NotFoundException if no user has [userId] */
    fun getByUserId(userId: UUID): Balance

    /**
     * Returns the balance and locks its row until the current transaction ends. Call only inside a transaction.
     *
     * @param userId
     * @throws NotFoundException if no user has [userId]
     */
    fun getByUserIdForUpdate(userId: UUID): Balance
}
