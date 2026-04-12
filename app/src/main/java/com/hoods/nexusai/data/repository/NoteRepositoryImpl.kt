package com.hoods.nexusai.data.repository

import com.hoods.nexusai.utils.AndroidSystemDataSource
import com.hoods.nexusai.domain.Note
import com.hoods.nexusai.domain.repository.NoteRepository
import com.hoods.nexusai.data.local.room.NoteDao
import com.hoods.nexusai.data.local.room.NoteEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.withContext

class NoteRepositoryImpl(
    private val noteDao: NoteDao,
    private val systemActionDataSource: AndroidSystemDataSource
) : NoteRepository {


    override suspend fun saveNote(note: Note) {
        // TODO: Generate Embedding and Save Note
        val noteEntity = NoteEntity(
            id = note.id,
            title = note.title,
            content = note.content,
            color = note.color,
            tags = note.tags,
            imagePath = note.imagePath,
            timestamp = note.timestamp,
            embedding = note.embedding 
        )
        withContext(Dispatchers.IO) {
            noteDao.insertNote(noteEntity)
        }
    }

    override suspend fun getSemanticResults(query: String): List<Note> = withContext(Dispatchers.Default) {
        // TODO: Implement Hybrid Search Logic (Lexical + Semantic)
        emptyList()
    }

    override suspend fun getAllNotes(): List<Note> = withContext(Dispatchers.IO) {
        noteDao.getAllNotes().map {
            Note(
                id = it.id,
                title = it.title,
                content = it.content,
                color = it.color,
                tags = it.tags,
                imagePath = it.imagePath,
                timestamp = it.timestamp,
                embedding = it.embedding
            )
        }
    }

    override suspend fun getNoteById(id: Long): Note? = withContext(Dispatchers.IO) {
        noteDao.getNoteById(id)?.let {
            Note(
                id = it.id,
                title = it.title,
                content = it.content,
                color = it.color,
                tags = it.tags,
                imagePath = it.imagePath,
                timestamp = it.timestamp,
                embedding = it.embedding
            )
        }
    }

    override suspend fun chatWithAgent(userInput: String): Flow<String> = flow {
        // TODO: Implement Agentic Tool Calling Loop
        emit("Gemini brain not initialized yet.")
    }
}
