package com.example.dependencyinversion.notes.core.domain


sealed interface DataError : Error {
    enum class Remote : DataError {
        REQUEST_TIMEOUT,
        TOO_MANY_REQUESTS,
        NO_INTERNET,
        NOT_FOUND,
        UNKNOWN,
        SERVER_ERROR,
        SERIALIZATION,
        BAD_REQUEST
    }
    enum class Local : DataError {
        MEMORY_FULL,
        UNKNOWN
    }
}





