package com.sina.qnote.data.caching

fun createDataStore(productPath: () -> String): DataStore<Preferences> =
    PreferenceDataStoreFactory.createWithPath(
        productFile = { productPath.toPath() }
    )


internal const val dataStoreFileName="quicknotes.preferences_pb"