package com.dip.keihisnap.domain.model

import com.dip.keihisnap.domain.error.DomainResult
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs

class PayeeTest {
    @Test
    fun `F07_正常_支払先を生成できる`() {
        val result = Payee.of("コンビニ")
        assertIs<DomainResult.Success<Payee>>(result)
        assertEquals("コンビニ", result.value.value)
    }

    @Test
    fun `F07_正常_前後の空白はトリムされる`() {
        val result = Payee.of("  コンビニ  ")
        assertIs<DomainResult.Success<Payee>>(result)
        assertEquals("コンビニ", result.value.value)
    }

    @Test
    fun `F07_異常_空文字は生成できない`() {
        val result = Payee.of("")
        assertIs<DomainResult.Failure>(result)
    }

    @Test
    fun `F07_異常_空白のみは生成できない`() {
        val result = Payee.of("   ")
        assertIs<DomainResult.Failure>(result)
    }

    @Test
    fun `NF07_toStringは中身を出さない`() {
        val payee = (Payee.of("秘密の店") as DomainResult.Success).value
        assertEquals("Payee(***)", payee.toString())
    }
}
