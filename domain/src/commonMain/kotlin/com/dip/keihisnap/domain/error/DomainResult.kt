package com.dip.keihisnap.domain.error

/**
 * domain 層の操作結果を表す型。
 *
 * data 層の例外はすべてこの型に変換し、UI 層に例外を漏らさない（NF-06）。
 */
sealed interface DomainResult<out T> {
    /** 成功。[value] に結果を持つ。 */
    data class Success<T>(val value: T) : DomainResult<T>

    /** 失敗。[error] にエラー情報を持つ。 */
    data class Failure(val error: DomainError) : DomainResult<Nothing>
}

/**
 * [DomainResult.Success] の値を変換する。
 * [DomainResult.Failure] はそのまま返す。
 */
inline fun <T, R> DomainResult<T>.map(transform: (T) -> R): DomainResult<R> = when (this) {
    is DomainResult.Success -> DomainResult.Success(transform(value))
    is DomainResult.Failure -> this
}

/**
 * [DomainResult.Success] の値を使って次の操作を行う。
 * [DomainResult.Failure] はそのまま返す。
 */
inline fun <T, R> DomainResult<T>.flatMap(transform: (T) -> DomainResult<R>): DomainResult<R> = when (this) {
    is DomainResult.Success -> transform(value)
    is DomainResult.Failure -> this
}

/**
 * [DomainResult.Success] なら値を、[DomainResult.Failure] なら null を返す。
 */
fun <T> DomainResult<T>.getOrNull(): T? = when (this) {
    is DomainResult.Success -> value
    is DomainResult.Failure -> null
}
