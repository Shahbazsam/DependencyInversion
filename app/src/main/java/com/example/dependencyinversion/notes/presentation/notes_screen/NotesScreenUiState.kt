package com.example.dependencyinversion.notes.presentation.notes_screen

import com.example.dependencyinversion.notes.domain.model.NotesModel

data class NotesScreenUiState(
    val isLoading: Boolean = false,
    val notes: List<NotesModel> = emptyList(),
    val error: String? = null,
    val updateSuccess: Boolean = false
)
