package com.example.dependencyinversion.notes.core.data

import com.example.dependencyinversion.notes.core.domain.DataError
import com.example.dependencyinversion.notes.core.domain.Result
import io.ktor.client.call.NoTransformationFoundException
import io.ktor.client.call.body
import io.ktor.client.statement.HttpResponse
import java.nio.channels.UnresolvedAddressException


suspend inline fun <reified T> safeCall(
    execute : () -> HttpResponse
) : Result<T , DataError.Remote> {
    val response = try {
        execute()
    }catch (e : java.net.SocketTimeoutException){
        return Result.Error(DataError.Remote.REQUEST_TIMEOUT)
    }catch (e: UnresolvedAddressException){
        return Result.Error(DataError.Remote.NO_INTERNET)
    }catch (e : Exception) {
        return Result.Error(DataError.Remote.UNKNOWN)
    }
    return responseToResult(response)
}

suspend inline fun <reified T> responseToResult(
    response: HttpResponse
) : Result<T, DataError.Remote>{
    return when(response.status.value){
        in 200..299 -> {
            try {
                Result.Success(response.body<T>())
            }catch (e: NoTransformationFoundException){
                Result.Error(DataError.Remote.SERIALIZATION)
            }
        }
        404 -> Result.Error(DataError.Remote.NOT_FOUND)
        429 -> Result.Error(DataError.Remote.TOO_MANY_REQUESTS)
        400 -> Result.Error(DataError.Remote.BAD_REQUEST)
        in 500..599 -> Result.Error(DataError.Remote.SERVER_ERROR)
        else -> Result.Error(DataError.Remote.UNKNOWN)
    }
}