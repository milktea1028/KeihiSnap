package com.dip.keihisnap.domain.model

import com.dip.keihisnap.domain.error.DomainResult
import kotlin.test.Test
import kotlin.test.assertIs

class ExpenseDateTest {
    @Test
    fun `F07_正常_今日の日付は生成できる`() {
        val result = ExpenseDate.of("2026-12-07", todayString = "2026-12-07")
        assertIs<DomainResult.Success<ExpenseDate>>(result)
    }

    @Test
    fun `F07_正常_過去の日付は生成できる`() {
        val result = ExpenseDate.of("2026-01-01", todayString = "2026-12-07")
        assertIs<DomainResult.Success<ExpenseDate>>(result)
    }

    @Test
    fun `F07_異常_未来日は生成できない`() {
        val result = ExpenseDate.of("2026-12-08", todayString = "2026-12-07")
        assertIs<DomainResult.Failure>(result)
    }
}
