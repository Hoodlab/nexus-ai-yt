package com.hoods.nexusai.domain.repository

import com.hoods.nexusai.domain.Note
import kotlinx.coroutines.flow.Flow

interface NoteRepository {
    suspend fun saveNote(note: Note)
    suspend fun getSemanticResults(query: String): List<Note>
    suspend fun chatWithAgent(userInput: String): Flow<String>
    suspend fun getAllNotes(): List<Note>
    suspend fun getNoteById(id: Long): Note?
}
