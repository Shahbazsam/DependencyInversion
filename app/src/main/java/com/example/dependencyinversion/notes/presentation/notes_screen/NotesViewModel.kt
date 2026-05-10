package com.example.dependencyinversion.notes.presentation.notes_screen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dependencyinversion.notes.core.domain.onError
import com.example.dependencyinversion.notes.core.domain.onSuccess
import com.example.dependencyinversion.notes.domain.model.NotesModel
import com.example.dependencyinversion.notes.domain.repository.NotesRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class NotesViewModel(
    private val repository: NotesRepository
): ViewModel() {

    private val _state = MutableStateFlow(NotesScreenUiState())
    val state = _state.asStateFlow()


    fun getNotes(){
        viewModelScope.launch {
            _state.update {
                it.copy(
                    isLoading = true
                )
            }
            repository
                .getNotes()
                .onSuccess { notesModels ->
                    _state.update {
                        it.copy(
                            isLoading = false,
                            notes = notesModels
                        )
                    }
                }
                .onError { dataErrorRemote ->
                    _state.update {
                        it.copy(
                            isLoading = false,
                            error = dataErrorRemote.name
                        )
                    }
                }

        }

    }

    fun updateNotes(notesModel: NotesModel){
        viewModelScope.launch {
            _state.update {
                it.copy(
                    isLoading = true
                )
            }
            repository
                .updateNotes(notesModel = notesModel)
                .onSuccess {
                    _state.update {
                        it.copy(
                            isLoading = false,
                            updateSuccess = true
                        )
                    }
                }
                .onError { dataErrorRemote ->
                    _state.update {
                        it.copy(
                            isLoading = false,
                            error = dataErrorRemote.name
                        )
                    }
                }
        }
    }
}