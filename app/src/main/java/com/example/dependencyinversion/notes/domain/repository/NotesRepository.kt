package com.example.dependencyinversion.notes.domain.repository

import com.example.dependencyinversion.notes.core.domain.DataError
import com.example.dependencyinversion.notes.core.domain.Result
import com.example.dependencyinversion.notes.domain.model.NotesModel


interface NotesRepository {
    suspend fun getNotes() : Result <List<NotesModel> , DataError.Remote>
    suspend fun updateNotes(notesModel: NotesModel) : Result<Unit, DataError.Remote>
}