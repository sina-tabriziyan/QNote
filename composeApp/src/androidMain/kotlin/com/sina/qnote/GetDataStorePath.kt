package com.sina.qnote

import android.content.Context
import android.preference.Preference
import com.sina.qnote.data.caching.dataStoreFileName

fun createDataStore(context: Context): DataStore<Preference> = createDataStore(
    productPath = { context.filesDir.resolve(dataStoreFileName).absolutePath }
)