package de.seuhd.campuscoffee.data.persistence.repositories

import de.seuhd.campuscoffee.data.persistence.entities.BalanceEntity
import jakarta.persistence.LockModeType
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Lock
import java.util.UUID

/**
 * Spring Data JPA repository for [BalanceEntity]. Spring Data implements this interface at runtime and derives the
 * query of each method from its name.
 */
interface BalanceRepository : JpaRepository<BalanceEntity, UUID> {
    /** Returns the balance of the user with [userId], or null.
     *
     * @param userId
     */
    fun findByUserId(userId: UUID): BalanceEntity?

    /**
     * Returns the balance of the user with [userId], or null, and locks its row until the transaction ends.
     *
     * @param userId
     */
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    fun findForUpdateByUserId(userId: UUID): BalanceEntity?
}
