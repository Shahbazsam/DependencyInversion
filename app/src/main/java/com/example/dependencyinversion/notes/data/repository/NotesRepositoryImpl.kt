package com.example.dependencyinversion.notes.data.repository

import com.example.dependencyinversion.notes.core.domain.DataError
import com.example.dependencyinversion.notes.core.domain.Result
import com.example.dependencyinversion.notes.core.domain.map
import com.example.dependencyinversion.notes.data.mapper.toDto
import com.example.dependencyinversion.notes.data.mapper.toModel
import com.example.dependencyinversion.notes.data.useCase.NotesUseCase
import com.example.dependencyinversion.notes.domain.model.NotesModel
import com.example.dependencyinversion.notes.domain.repository.NotesRepository

class NotesRepositoryImpl(
    private val useCase: NotesUseCase
) : NotesRepository {
    override suspend fun getNotes(): Result<List<NotesModel> , DataError.Remote > {
        return useCase
            .getNotes()
            .map { noteList->
                noteList.map { notesDto ->
                    notesDto.toModel()
                }
            }
    }

    override suspend fun updateNotes(notesModel: NotesModel): Result<Unit, DataError.Remote> {
        return useCase
            .updateNotes(notesDto = notesModel.toDto())
    }
}