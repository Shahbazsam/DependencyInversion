package com.example.dependencyinversion.notes.core.data

import com.example.dependencyinversion.notes.core.auth.TokenProvider
import io.ktor.client.HttpClient
import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.engine.okhttp.OkHttp
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.request.accept
import io.ktor.http.ContentType
import io.ktor.http.HttpHeaders
import io.ktor.http.URLProtocol
import io.ktor.http.contentType

object HttpClientFactory {
    fun create(tokenProvider: TokenProvider) : HttpClient {

        return HttpClient(engineFactory = OkHttp ){

            install(Logging){
                logger = object : Logger {
                    override fun log(message: String) {
                        println(message)
                    }
                }
                level = LogLevel.ALL
            }
            install(HttpTimeout){
                requestTimeoutMillis = 20_000L
            }
            defaultRequest {
                contentType(ContentType.Application.Json)
                accept(ContentType.Application.Json)
                url {
                    protocol = URLProtocol.HTTP
                    host = "www.cb"
                    port = 8080
                }
                tokenProvider.getToken()?.let { token ->
                    headers.append(HttpHeaders.Authorization , "Bearer $token")
                }
            }
        }
    }
}