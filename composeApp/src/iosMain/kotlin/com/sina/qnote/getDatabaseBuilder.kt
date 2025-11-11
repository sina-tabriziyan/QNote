package com.sina.qnote

import androidx.room.Room
import androidx.room.RoomDatabase
import com.sina.qnote.data.db.NoteDatabase
import kotlinx.cinterop.ExperimentalForeignApi
import platform.Foundation.NSDocumentDirectory
import platform.Foundation.NSFileManager
import platform.Foundation.NSUserDomainMask


fun getDatabaseBuilder(): RoomDatabase.Builder<NoteDatabase> {
    return Room.databaseBuilder(name = getDocumentPath() + "/note_database.db")
}

@OptIn(ExperimentalForeignApi::class)
fun getDocumentPath(): String =
    requireNotNull(
        NSFileManager.defaultManager.URLForDirectory(
            directory = NSDocumentDirectory,
            inDomain = NSUserDomainMask,
            appropriateForURL = null,
            create = false,
            error = null
        )?.path
    )
