package de.seuhd.campuscoffee.domain.implementation

import de.seuhd.campuscoffee.domain.exceptions.NotFoundException
import de.seuhd.campuscoffee.domain.exceptions.ValidationException
import de.seuhd.campuscoffee.domain.model.Balance
import de.seuhd.campuscoffee.domain.model.User
import de.seuhd.campuscoffee.domain.ports.data.BalanceDataService
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.ValueSource
import org.mockito.kotlin.any
import org.mockito.kotlin.mock
import org.mockito.kotlin.never
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever
import java.util.UUID

/**
 * Unit tests for [BalanceServiceImpl] with a Mockito mock of [BalanceDataService].
 */
class BalanceServiceTest {
    private val dataService: BalanceDataService = mock()
    private val service = BalanceServiceImpl(dataService)

    private val userId: UUID = UUID(0L, 1L)

    private val user =
        User(
            id = userId,
            loginName = "max",
            emailAddress = "max@se.de",
            firstName = "Max",
            lastName = "M"
        )

    private fun balance(amountInCents: Long) = Balance(id = UUID(0L, 600L), user = user, amountInCents = amountInCents)

    @Test
    fun `getByUserId returns the balance from the data port`() {
        whenever(dataService.getByUserId(userId)).thenReturn(balance(500))

        assertThat(service.getByUserId(userId)).isEqualTo(balance(500))
    }

    @Test
    fun `recordExpense of 1000 euros raises the balance by 100000 cents`() {
        whenever(dataService.getByUserIdForUpdate(userId)).thenReturn(balance(200))
        whenever(dataService.upsert(any())).thenAnswer { it.arguments[0] as Balance }

        val result = service.recordExpense(userId, 100_000)

        assertThat(result.amountInCents).isEqualTo(100_200)
        verify(dataService).upsert(balance(100_200))
    }

    @Test
    fun `recordExpense of 0,01 euro raises the balance by one cent`() {
        whenever(dataService.getByUserIdForUpdate(userId)).thenReturn(balance(200))
        whenever(dataService.upsert(any())).thenAnswer { it.arguments[0] as Balance }

        val result = service.recordExpense(userId, 1)

        assertThat(result.amountInCents).isEqualTo(201)
    }

    @ParameterizedTest
    @ValueSource(longs = [-1, 0, 100_001])
    fun `recordExpense outside 1 to 100000 throws ValidationException and writes nothing`(amountInCents: Long) {
        assertThrows<ValidationException> { service.recordExpense(userId, amountInCents) }
        verify(dataService, never()).upsert(any())
    }

    @Test
    fun `recordExpense for an unknown user throws NotFoundException and writes nothing`() {
        whenever(dataService.getByUserIdForUpdate(userId))
            .thenThrow(NotFoundException(User::class.java, userId))

        assertThrows<NotFoundException> { service.recordExpense(userId, 100) }
        verify(dataService, never()).upsert(any())
    }
}
