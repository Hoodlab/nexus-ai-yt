package com.hoods.nexusai.data.remote.embeddings


import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.statement.bodyAsText
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.http.isSuccess

class GeminiTextEmbedder(
    private val httpClient: HttpClient,
    private val apiKey: String
) {
    suspend fun embedText(text: String): List<Float> {
        val url = "https://generativelanguage.googleapis.com/v1beta/models/gemini-embedding-2-preview:embedContent?key=$apiKey"
        val response = httpClient.post(url){
            contentType(ContentType.Application.Json)
            setBody(
                GeminiEmbeddingRequest(
                    content = GeminiContent(parts = listOf(GeminiPart(text)))
                )
            )


        }
        if (!response.status.isSuccess()) {
            val errorBody = response.bodyAsText()
            throw Exception("API Error: ${response.status.value} - $errorBody")
        }
        val result:GeminiEmbeddingResponse = response.body()
        return result.embedding.values

    }
}