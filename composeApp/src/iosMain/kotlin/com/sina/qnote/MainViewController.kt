package com.sina.qnote

import androidx.compose.ui.window.ComposeUIViewController
import com.sina.qnote.data.db.getNoteDatabase

fun MainViewController() = ComposeUIViewController { App(
    getNoteDatabase(getDatabaseBuilder())
) }