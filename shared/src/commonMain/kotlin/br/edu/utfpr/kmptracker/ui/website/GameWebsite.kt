package br.edu.utfpr.kmptracker.ui.website

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

/** Exibe uma página web com o componente nativo de cada plataforma. */
@Composable
expect fun GameWebsite(url: String, modifier: Modifier = Modifier)
