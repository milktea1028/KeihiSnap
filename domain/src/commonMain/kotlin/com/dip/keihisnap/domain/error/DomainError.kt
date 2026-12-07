package com.dip.keihisnap.domain.error

/**
 * domain 層のエラー種別（NF-06）。
 *
 * data 層の例外はこのいずれかに分類して [DomainResult.Failure] に包む。
 */
sealed interface DomainError {
    /** 通信エラー（タイムアウト、DNS、接続不可など）。 */
    data class Network(val message: String? = null) : DomainError

    /** 入力値の検証エラー。[field] でどの項目が不正かを示す。 */
    data class Validation(val field: ValidationField, val reason: String? = null) : DomainError

    /** サーバー側で先に更新されていた（F-13）。 */
    data class Conflict(val message: String? = null) : DomainError

    /** 認証切れ・権限不足。再サインインを促す（UC-01 2b）。 */
    data object Unauthorized : DomainError

    /** 上記に分類できないエラー。 */
    data class Unknown(val message: String? = null) : DomainError
}

/**
 * 検証エラーの対象項目（F-07）。
 */
enum class ValidationField {
    /** 金額（1〜9,999,999 円） */
    Amount,
    /** 日付（未来日不可） */
    Date,
    /** 支払先（必須） */
    Payee,
    /** カテゴリ */
    Category,
    /** 差戻し理由（空不可） */
    RejectionReason,
    /** ステータス遷移（許可されない遷移） */
    StatusTransition,
}
