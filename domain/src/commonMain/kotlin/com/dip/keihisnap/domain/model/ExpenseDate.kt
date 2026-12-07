package com.dip.keihisnap.domain.model

import com.dip.keihisnap.domain.error.DomainError
import com.dip.keihisnap.domain.error.DomainResult
import com.dip.keihisnap.domain.error.ValidationField

/**
 * 経費の日付。
 *
 * 不変条件：未来日は不可（F-07）。
 * ISO 8601 の日付文字列（yyyy-MM-dd）で保持する。
 *
 * @property value ISO 8601 形式の日付文字列
 */
@JvmInline
value class ExpenseDate private constructor(val value: String) {
    companion object {
        /**
         * 検証して [ExpenseDate] を作る。
         *
         * @param dateString ISO 8601 形式（yyyy-MM-dd）
         * @param todayString 今日の日付（ISO 8601）。Clock から取得して渡す
         * @return 未来日でなければ成功。未来日なら Validation エラー
         */
        fun of(dateString: String, todayString: String): DomainResult<ExpenseDate> =
            if (dateString <= todayString) {
                DomainResult.Success(ExpenseDate(dateString))
            } else {
                DomainResult.Failure(DomainError.Validation(ValidationField.Date))
            }
    }
}
