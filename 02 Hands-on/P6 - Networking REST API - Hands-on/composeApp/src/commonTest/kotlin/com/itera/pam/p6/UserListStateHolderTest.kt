package com.itera.pam.p6

import com.itera.pam.p6.latihan.*
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.runTest
import kotlin.test.*

class UserListStateHolderTest {
    @Test
    fun loadingBerubahMenjadiSuccessSetelahDataDiterima() = runTest {
        val response = CompletableDeferred<List<RemoteUser>>()
        val holder = UserListStateHolder(UserRepository { response.await() })
        val job = launch(start = CoroutineStart.UNDISPATCHED) { holder.load() }
        assertEquals(UiState.Loading, holder.state.value)
        val users = listOf(RemoteUser(1, "Andi", "andi@mail.com"))
        response.complete(users)
        job.join()
        assertEquals(UiState.Success(users), holder.state.value)
    }

    @Test
    fun errorBisaDicobaUlangHinggaBerhasil() = runTest {
        var attempts = 0
        val holder = UserListStateHolder(UserRepository {
            if (attempts++ == 0) error("Jaringan putus")
            emptyList()
        })
        holder.load()
        assertEquals(UiState.Error("Jaringan putus"), holder.state.value)
        holder.load()
        assertEquals(UiState.Success(emptyList()), holder.state.value)
    }

    @Test
    fun pembatalanTidakDiubahMenjadiErrorJaringan() = runTest {
        val holder = UserListStateHolder(UserRepository { throw CancellationException("Batal") })
        assertFailsWith<CancellationException> { holder.load() }
    }
}
