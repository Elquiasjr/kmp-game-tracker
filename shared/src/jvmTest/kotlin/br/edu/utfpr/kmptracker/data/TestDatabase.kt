package br.edu.utfpr.kmptracker.data

import androidx.room3.Room
import br.edu.utfpr.kmptracker.data.local.AppDatabase
import br.edu.utfpr.kmptracker.data.local.buildDatabase

/** Mesmo banco do app, com driver e configuração reais, mas em memória. */
fun inMemoryDatabase(): AppDatabase =
    buildDatabase(Room.inMemoryDatabaseBuilder<AppDatabase>())
