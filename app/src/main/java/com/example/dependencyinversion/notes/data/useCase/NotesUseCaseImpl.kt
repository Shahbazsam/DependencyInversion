package com.example.dependencyinversion.notes.data.useCase

import com.example.dependencyinversion.notes.core.data.safeCall
import com.example.dependencyinversion.notes.core.domain.DataError
import com.example.dependencyinversion.notes.core.domain.Result
import com.example.dependencyinversion.notes.data.dtos.NotesDto
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.HttpHeaders
import io.ktor.http.contentType

class NotesUseCaseImpl(
    private val httpClient: HttpClient,
) : NotesUseCase {
    override suspend fun getNotes(): Result <List<NotesDto> , DataError.Remote> {

        return safeCall<List<NotesDto>> {
            httpClient.get(
                urlString = ""
            )
        }
    }

    override suspend fun updateNotes(notesDto: NotesDto): Result<Unit, DataError.Remote> {
        return safeCall<Unit> {
            httpClient.post(
                urlString = ""
            ){
                contentType(ContentType.Application.Json)
                setBody(notesDto)
            }
        }
    }
}