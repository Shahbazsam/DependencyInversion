package com.example.dependencyinversion.notes.data.mapper

import com.example.dependencyinversion.notes.data.dtos.NotesDto
import com.example.dependencyinversion.notes.domain.model.NotesModel


fun NotesDto.toModel() : NotesModel {
    return NotesModel(
        id = id,
        name = name,
        description = description
    )
}


fun NotesModel.toDto() : NotesDto {
    return NotesDto(
        id = id,
        name = name,
        description = description
    )
}




