package br.edu.utfpr.kmptracker.data.local

import androidx.room3.Room
import androidx.room3.RoomDatabase
import java.io.File

fun databaseBuilder(): RoomDatabase.Builder<AppDatabase> {
    // Banco em ~/.kmptracker/kmp_tracker.db
    val dbFile = File(System.getProperty("user.home"), ".kmptracker/kmp_tracker.db")
    dbFile.parentFile?.mkdirs()
    return Room.databaseBuilder<AppDatabase>(name = dbFile.absolutePath)
}
