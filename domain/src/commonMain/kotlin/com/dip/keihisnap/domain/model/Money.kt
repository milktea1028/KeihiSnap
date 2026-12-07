package com.dip.keihisnap.domain.model

import com.dip.keihisnap.domain.error.DomainError
import com.dip.keihisnap.domain.error.DomainResult
import com.dip.keihisnap.domain.error.ValidationField

/**
 * 経費の金額（円）。
 *
 * 不変条件：[MIN_YEN] 以上 [MAX_YEN] 以下（F-07）。
 * 範囲外の値では生成できない。
 */
@JvmInline
value class Money private constructor(val yen: Long) {
    companion object {
        /** 金額の下限（F-07）。0 円の経費は登録させない。 */
        const val MIN_YEN = 1L

        /** 金額の上限（F-07。要件定義書では要確認）。 */
        const val MAX_YEN = 9_999_999L

        /**
         * 検証して [Money] を作る。
         *
         * @param yen 円単位の金額
         * @return 範囲内なら成功。範囲外なら Validation エラー
         */
        fun of(yen: Long): DomainResult<Money> =
            if (yen in MIN_YEN..MAX_YEN) {
                DomainResult.Success(Money(yen))
            } else {
                DomainResult.Failure(DomainError.Validation(ValidationField.Amount))
            }
    }

    override fun toString(): String = "${yen}円"
}
