package com.example.dependencyinversion.notes.presentation.notes_screen

import com.example.dependencyinversion.notes.domain.model.NotesModel

sealed interface NotesEvent {
    data class UpdateNotes(val notes : NotesModel) : NotesEvent
}