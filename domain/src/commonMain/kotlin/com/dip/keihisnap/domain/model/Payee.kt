package com.dip.keihisnap.domain.model

import com.dip.keihisnap.domain.error.DomainError
import com.dip.keihisnap.domain.error.DomainResult
import com.dip.keihisnap.domain.error.ValidationField

/**
 * 支払先の名称。
 *
 * 不変条件：空文字・空白のみは不可（F-07）。
 */
@JvmInline
value class Payee private constructor(val value: String) {
    companion object {
        /**
         * 検証して [Payee] を作る。
         *
         * @param value 支払先の名称
         * @return 空でなければ成功。空なら Validation エラー
         */
        fun of(value: String): DomainResult<Payee> {
            val trimmed = value.trim()
            return if (trimmed.isNotEmpty()) {
                DomainResult.Success(Payee(trimmed))
            } else {
                DomainResult.Failure(DomainError.Validation(ValidationField.Payee))
            }
        }
    }

    /** ログに支払先を出さない（NF-07）。 */
    override fun toString(): String = "Payee(***)"
}
