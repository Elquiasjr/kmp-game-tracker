package br.edu.utfpr.kmptracker.ui.detail

import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.v2.runComposeUiTest
import androidx.compose.ui.test.waitUntilExactlyOneExists
import br.edu.utfpr.kmptracker.data.GameRepository
import br.edu.utfpr.kmptracker.data.inMemoryDatabase
import br.edu.utfpr.kmptracker.data.remote.fakeRawgApi
import br.edu.utfpr.kmptracker.platform.ShareResult
import br.edu.utfpr.kmptracker.platform.ShareService
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlinx.coroutines.runBlocking

class DetailScreenShareTest {

    private class FakeShareService : ShareService {
        val shared = mutableListOf<String>()
        override fun share(text: String): ShareResult {
            shared += text
            return ShareResult.COPIED_TO_CLIPBOARD
        }
    }

    @OptIn(ExperimentalTestApi::class)
    @Test
    fun compartilharEnviaNomeELinkEAvisaACopia() = runComposeUiTest {
        val repository = GameRepository(fakeRawgApi(), inMemoryDatabase().gameDao())
        runBlocking { repository.refreshSearch("witcher") } // jogo no banco
        val share = FakeShareService()

        setContent {
            DetailScreen(
                gameId = 3328,
                onBack = {},
                onOpenWebsite = {},
                viewModel = DetailViewModel(3328, repository),
                shareService = share,
            )
        }

        waitUntilExactlyOneExists(hasText("Compartilhar"), timeoutMillis = 5_000)
        onNodeWithText("Compartilhar").performClick()

        assertEquals("The Witcher 3: Wild Hunt — https://rawg.io", share.shared.single())
        waitUntilExactlyOneExists(hasText("Link copiado."), timeoutMillis = 5_000)
    }
}
