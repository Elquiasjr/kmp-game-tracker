package br.edu.utfpr.kmptracker.data

import br.edu.utfpr.kmptracker.data.remote.GameDto
import br.edu.utfpr.kmptracker.data.remote.NamedDto
import kotlin.test.Test
import kotlin.test.assertEquals

class MappersTest {

    private val listDto = GameDto(
        id = 1,
        name = "Hades",
        released = "2020-09-17",
        rating = 4.46,
        genres = listOf(NamedDto(1, "Action"), NamedDto(2, "Indie")),
    )

    @Test
    fun notaUsaVirgulaEUmaCasaDecimal() {
        assertEquals("4,5", 4.46.formatRating())
        assertEquals("3,0", 2.96.formatRating())
    }

    @Test
    fun dataIsoViraFormatoBrasileiro() {
        assertEquals("18/05/2015", "2015-05-18".toBrazilianDate())
    }

    @Test
    fun formatoDesconhecidoVoltaSemMudanca() {
        assertEquals("2015", "2015".toBrazilianDate())
    }

    @Test
    fun descricaoSalvaEPreservadaQuandoAListaNaoATraz() {
        val cached = listDto.copy(descriptionRaw = "Roguelike no submundo grego").toEntity(now = 0, existing = null)

        val updated = listDto.toEntity(now = 10, existing = cached)

        assertEquals("Roguelike no submundo grego", updated.description)
        assertEquals(10L, updated.cachedAt)
    }

    @Test
    fun generosSobrevivemAoBanco() {
        val entity = listDto.toEntity(now = 0, existing = null)
        assertEquals("Action|Indie", entity.genres)
        assertEquals(listOf("Action", "Indie"), entity.toDomain().genres)
    }
}
