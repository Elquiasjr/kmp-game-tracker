package br.edu.utfpr.kmptracker

/** Declarada no código comum e implementada em cada plataforma com `actual`. */
interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
