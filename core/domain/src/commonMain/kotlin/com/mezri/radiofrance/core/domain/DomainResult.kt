package com.mezri.radiofrance.core.domain

sealed interface DomainResult<T> {
    data class Success<T>(val value: T) : DomainResult<T>
    data class Failure<T>(val error: DomainError) : DomainResult<T>
}

sealed interface DomainError {
    data object Unknown : DomainError
}