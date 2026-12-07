package com.dip.keihisnap.domain.model

import com.dip.keihisnap.domain.error.DomainResult
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs

class RejectionReasonTest {
    @Test
    fun `F15_正常_差戻し理由を生成できる`() {
        val result = RejectionReason.of("金額が違います")
        assertIs<DomainResult.Success<RejectionReason>>(result)
    }

    @Test
    fun `F15_異常_空文字は生成できない`() {
        val result = RejectionReason.of("")
        assertIs<DomainResult.Failure>(result)
    }

    @Test
    fun `F15_異常_空白のみは生成できない`() {
        val result = RejectionReason.of("   ")
        assertIs<DomainResult.Failure>(result)
    }

    @Test
    fun `NF07_toStringは中身を出さない`() {
        val reason = (RejectionReason.of("秘密") as DomainResult.Success).value
        assertEquals("RejectionReason(***)", reason.toString())
    }
}
