package com.sina.qnote

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase
import com.sina.qnote.data.db.NoteDatabase


fun getDatabaseBuilder(context: Context): RoomDatabase.Builder<NoteDatabase> {
    return Room.databaseBuilder(
        context.applicationContext, NoteDatabase::class.java,
        context.applicationContext.getDatabasePath("note_db").path
    )
}