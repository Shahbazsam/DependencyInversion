package com.example.dependencyinversion.notes.data.useCase

import com.example.dependencyinversion.notes.core.domain.DataError
import com.example.dependencyinversion.notes.core.domain.Result
import com.example.dependencyinversion.notes.data.dtos.NotesDto

interface NotesUseCase {
    suspend fun getNotes() : Result<List<NotesDto>, DataError.Remote>
    suspend fun updateNotes(notesDto: NotesDto) : Result<Unit ,  DataError.Remote>
}