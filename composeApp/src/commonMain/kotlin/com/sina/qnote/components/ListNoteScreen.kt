package com.sina.qnote.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.Black
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sina.qnote.model.Note
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun ListNoteScreen(notes: List<Note>) {
    LazyColumn { items(notes) { note -> NoteItem(note) } }
}

fun getRandomColor(): Color {
    return Color((155..255).random(), (155..255).random(), (155..255).random())
}


@Composable
fun NoteItem(note: Note) {
    Box(
        modifier = Modifier.padding(8.dp).fillMaxWidth().padding(8.dp)
            .clip(RoundedCornerShape(8.dp)).background(getRandomColor())
    ) {
        Text(text = note.title, fontSize = 22.sp, color = Black)
    }
}

@Preview(showBackground = true)
@Composable
private fun NoteItemPreview() {
    ListNoteScreen(
        listOf(
            Note("title1", "content1"), Note("title2", "content2"),
            Note("title1", "content1"), Note("title2", "content2"),
            Note("title1", "content1"), Note("title2", "content2"),
        )
    )
}
