package com.sina.qnote.data

import androidx.room.Room
import androidx.room.RoomDatabase
import com.sina.qnote.data.caching.createDataStore
import com.sina.qnote.data.caching.dataStoreFileName
import com.sina.qnote.data.db.NoteDatabase
import kotlinx.cinterop.ExperimentalForeignApi
import platform.Foundation.NSDocumentDirectory
import platform.Foundation.NSFileManager
import platform.Foundation.NSUserDomainMask


fun getDatabaseBuilder(): DataStore<Preferences> {
    return createDataStore(
        productPath = {
            getDocumentPath() + "/${dataStoreFileName}"
        }
    )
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
