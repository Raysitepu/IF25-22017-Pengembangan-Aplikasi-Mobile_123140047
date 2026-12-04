package com.itera.pam.p10

import com.itera.pam.p10.latihan.RealAiRepository
import com.itera.pam.p10.latihan.buildPrompt
import io.ktor.client.HttpClient
import io.ktor.client.engine.mock.MockEngine
import io.ktor.client.engine.mock.respond
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.http.*
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.test.runTest
import kotlinx.serialization.json.Json
import kotlin.test.*

class RealAiRepositoryTest {
    private fun configuredClient(engine: MockEngine) = HttpClient(engine) {
        install(ContentNegotiation) { json(Json { ignoreUnknownKeys = true }) }
    }

    private fun client(response: String) = configuredClient(MockEngine {
        assertEquals(HttpMethod.Post, it.method)
        assertEquals("test-key", it.headers["x-goog-api-key"])
        assertTrue(it.url.encodedPath.endsWith(":generateContent"))
        respond(response, headers = headersOf(HttpHeaders.ContentType, "application/json"))
    })

    @Test
    fun membacaSemuaBagianTeksJawabanGemini() = runTest {
        val http = client("""{"candidates":[{"content":{"parts":[{"text":"Halo, "},{"text":"Kotlin!"}]}}],"usageMetadata":{}}""")
        try {
            val result = RealAiRepository(http, "test-key").ask("Halo")
            assertEquals("Halo, Kotlin!", result.getOrThrow())
        } finally { http.close() }
    }

    @Test
    fun responsTanpaCandidateMenghasilkanFailure() = runTest {
        val http = client("""{"promptFeedback":{"blockReason":"SAFETY"}}""")
        try {
            assertTrue(RealAiRepository(http, "test-key").ask("Halo").isFailure)
        } finally { http.close() }
    }

    @Test
    fun kegagalanJaringanMenghasilkanFailure() = runTest {
        val http = configuredClient(MockEngine { throw IllegalStateException("Offline") })
        try {
            val result = RealAiRepository(http, "test-key").ask("Halo")
            assertEquals("Offline", result.exceptionOrNull()?.message)
        } finally { http.close() }
    }

    @Test
    fun pembatalanTetapDiteruskanKeCoroutinePemanggil() = runTest {
        val http = configuredClient(MockEngine { throw CancellationException("Batal") })
        try {
            assertFailsWith<CancellationException> { RealAiRepository(http, "test-key").ask("Halo") }
        } finally { http.close() }
    }

    @Test
    fun promptMemuatInstruksiDanPertanyaanPengguna() {
        val prompt = buildPrompt(" Apa itu KMP? ")
        assertTrue(prompt.contains("maksimal 2 kalimat"))
        assertTrue(prompt.endsWith("Pertanyaan pengguna: Apa itu KMP?"))
    }
}
