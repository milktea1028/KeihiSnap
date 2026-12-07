package com.dip.keihisnap.domain.model

import com.dip.keihisnap.domain.error.DomainError
import com.dip.keihisnap.domain.error.DomainResult
import com.dip.keihisnap.domain.error.ValidationField

/**
 * 差戻し理由。
 *
 * 不変条件：空文字・空白のみは不可（F-15）。
 */
@JvmInline
value class RejectionReason private constructor(val value: String) {
    companion object {
        /**
         * 検証して [RejectionReason] を作る。
         *
         * @param value 差戻し理由のテキスト
         * @return 空でなければ成功。空なら Validation エラー
         */
        fun of(value: String): DomainResult<RejectionReason> {
            val trimmed = value.trim()
            return if (trimmed.isNotEmpty()) {
                DomainResult.Success(RejectionReason(trimmed))
            } else {
                DomainResult.Failure(DomainError.Validation(ValidationField.RejectionReason))
            }
        }
    }

    /** ログに差戻し理由を出さない（NF-07）。 */
    override fun toString(): String = "RejectionReason(***)"
}
