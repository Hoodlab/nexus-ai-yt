package com.hoods.nexusai.di

import com.hoods.nexusai.utils.AndroidSystemDataSource
import com.hoods.nexusai.utils.K
import com.hoods.nexusai.domain.repository.NoteRepository
import com.hoods.nexusai.domain.usecases.*
import com.hoods.nexusai.data.repository.NoteRepositoryImpl
import com.hoods.nexusai.data.local.room.SmartNoteDatabase
import com.hoods.nexusai.data.remote.embeddings.GeminiTextEmbedder
import com.hoods.nexusai.ui.NoteViewModel
import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val databaseModule = module {
    single { SmartNoteDatabase.getDatabase(androidContext()) }
    single { get<SmartNoteDatabase>().noteDao() }
    single { AndroidSystemDataSource(androidContext()) }
}

val networkModule = module {
    single {
        HttpClient {
            install(ContentNegotiation) {
                json(Json { ignoreUnknownKeys = true })
            }
        }
    }
    factory { GeminiTextEmbedder(httpClient = get(), apiKey = K.apiKey) }

}

val appModule = module {
    single<NoteRepository> {
        NoteRepositoryImpl(
            noteDao = get(),
            systemActionDataSource = get(),
            embedder = get()
        )
    }

    factory { GetNotesUseCase(repository = get()) }
    factory { SearchNotesUseCase(repository = get()) }
    factory { ExecuteAgentCommandUseCase(repository = get()) }
    factory { SaveNoteUseCase(repository = get()) }
    factory { GetNoteByIdUseCase(repository = get()) }

    viewModel {
        NoteViewModel(
            getNotesUseCase = get(),
            searchNotesUseCase = get(),
            executeAgentCommandUseCase = get(),
            saveNoteUseCase = get(),
            getNoteByIdUseCase = get()
        )
    }
}
