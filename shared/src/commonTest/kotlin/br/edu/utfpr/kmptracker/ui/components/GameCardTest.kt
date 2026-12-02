package br.edu.utfpr.kmptracker.ui.components

import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.v2.runComposeUiTest
import br.edu.utfpr.kmptracker.domain.Game
import kotlin.test.Test
import kotlin.test.assertEquals

class GameCardTest {

    private val witcher = Game(
        id = 3328,
        name = "The Witcher 3: Wild Hunt",
        released = "2015-05-18",
        imageUrl = null, // sem imagem: o teste não depende de rede
        rating = 4.66,
        metacritic = 92,
        genres = listOf("RPG"),
        description = null,
        website = null,
    )

    @OptIn(ExperimentalTestApi::class)
    @Test
    fun cartaoMostraNomeNotaEAnoERespondeAoToque() = runComposeUiTest {
        var clicks = 0
        setContent { GameCard(witcher, onClick = { clicks++ }) }

        onNodeWithText("The Witcher 3: Wild Hunt").assertExists()
        onNodeWithText("Nota 4,7 · 2015").assertExists()

        onNodeWithText("The Witcher 3: Wild Hunt").performClick()
        assertEquals(1, clicks)
    }
}
