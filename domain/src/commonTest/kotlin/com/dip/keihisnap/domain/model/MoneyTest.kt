package com.dip.keihisnap.domain.model

import com.dip.keihisnap.domain.error.DomainError
import com.dip.keihisnap.domain.error.DomainResult
import com.dip.keihisnap.domain.error.ValidationField
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs

class MoneyTest {
    @Test
    fun `F07_正常_1円は生成できる`() {
        val result = Money.of(Money.MIN_YEN)
        assertIs<DomainResult.Success<Money>>(result)
        assertEquals(1L, result.value.yen)
    }

    @Test
    fun `F07_正常_9999999円は生成できる`() {
        val result = Money.of(Money.MAX_YEN)
        assertIs<DomainResult.Success<Money>>(result)
        assertEquals(9_999_999L, result.value.yen)
    }

    @Test
    fun `F07_異常_0円は生成できない`() {
        val result = Money.of(0L)
        assertIs<DomainResult.Failure>(result)
        val error = result.error
        assertIs<DomainError.Validation>(error)
        assertEquals(ValidationField.Amount, error.field)
    }

    @Test
    fun `F07_異常_負の金額は生成できない`() {
        val result = Money.of(-1L)
        assertIs<DomainResult.Failure>(result)
    }

    @Test
    fun `F07_異常_10000000円は生成できない`() {
        val result = Money.of(10_000_000L)
        assertIs<DomainResult.Failure>(result)
    }
}
