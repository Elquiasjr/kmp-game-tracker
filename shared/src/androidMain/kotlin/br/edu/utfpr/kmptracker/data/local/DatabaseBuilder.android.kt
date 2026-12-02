package br.edu.utfpr.kmptracker.data.local

import android.content.Context
import androidx.room3.Room
import androidx.room3.RoomDatabase

fun databaseBuilder(context: Context): RoomDatabase.Builder<AppDatabase> {
    val appContext = context.applicationContext
    val dbFile = appContext.getDatabasePath("kmp_tracker.db")
    return Room.databaseBuilder<AppDatabase>(context = appContext, name = dbFile.absolutePath)
}
