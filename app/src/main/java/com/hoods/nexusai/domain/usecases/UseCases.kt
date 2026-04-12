package com.hoods.nexusai.domain.usecases

import com.hoods.nexusai.domain.Note
import com.hoods.nexusai.domain.repository.NoteRepository
import kotlinx.coroutines.flow.Flow

class GetNotesUseCase(private val repository: NoteRepository) {
    suspend operator fun invoke(): List<Note> {
        return repository.getAllNotes()
    }
}

class SearchNotesUseCase(private val repository: NoteRepository) {
    suspend operator fun invoke(query: String): List<Note> {
        return repository.getSemanticResults(query)
    }
}

class ExecuteAgentCommandUseCase(private val repository: NoteRepository) {
    suspend operator fun invoke(userInput: String): Flow<String> {
        return repository.chatWithAgent(userInput)
    }
}

class SaveNoteUseCase(private val repository: NoteRepository) {
    suspend operator fun invoke(note: Note) {
        repository.saveNote(note)
    }
}

class GetNoteByIdUseCase(private val repository: NoteRepository) {
    suspend operator fun invoke(id: Long): Note? {
        return repository.getNoteById(id)
    }
}
