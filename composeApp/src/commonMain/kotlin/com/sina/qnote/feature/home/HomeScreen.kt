package com.sina.qnote.feature.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color.Companion.Transparent
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.sina.qnote.HomeViewModel
import com.sina.qnote.components.ListNoteScreen
import com.sina.qnote.data.db.NoteDatabase
import com.sina.qnote.model.Note
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.painterResource
import qnote.composeapp.generated.resources.Res
import qnote.composeapp.generated.resources.rafiki

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(database: NoteDatabase, navController: NavController) {
    val viewModel = viewModel { HomeViewModel(database) }
    val bottomSheetState = rememberModalBottomSheetState()
    var showBottomSheet by remember { mutableStateOf(false) }
    val coroutineScope = rememberCoroutineScope()

    val email = navController.currentBackStackEntry?.savedStateHandle?.getStateFlow("email", "")
        ?.collectAsStateWithLifecycle()



    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = { showBottomSheet = true }, shape = CircleShape) {
                Text("+", fontSize = 18.sp)
            }
        }
    ) {
        val notes = viewModel.notes.collectAsStateWithLifecycle(emptyList())
        Column(modifier = Modifier.padding(it)) {
            Box(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "Note!",
                    modifier = Modifier.fillMaxWidth().padding(16.dp).align(Alignment.Center),
                    fontSize = 20.sp
                )

                Row(
                    modifier = Modifier.align(Alignment.CenterEnd),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    email?.value?.let {
                        Text(it)
                    }

                    Image(
                        painterResource(Res.drawable.rafiki),
                        contentDescription = null,
                        modifier = Modifier.padding(end = 16.dp).size(48.dp).clickable {
                            navController.navigate("signup")
                        }
                    )
                }
            }
            if (notes.value.isNotEmpty()) ListNoteScreen(notes.value)
            else EmptyView()
        }
        if (showBottomSheet) {
            ModalBottomSheet(
                onDismissRequest = { showBottomSheet = false },
                sheetState = bottomSheetState
            ) {
                AddItemDialog(
                    onCancel = {
                        coroutineScope.launch { bottomSheetState.hide() }
                        showBottomSheet = false
                    },
                    onSave = {
                        viewModel.addNote(it)

                        coroutineScope.launch { bottomSheetState.hide() }
                        showBottomSheet = false
                    }
                )
            }
        }
    }
}

@Composable
fun AddItemDialog(onCancel: () -> Unit, onSave: (Note) -> Unit) {

    var title by remember { mutableStateOf("") }
    var content by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp)) {
        val colors = TextFieldDefaults.colors(
            focusedContainerColor = Transparent,
            unfocusedContainerColor = Transparent,
        )

        TextField(
            value = title, onValueChange = { title = it }, colors = colors,
            modifier = Modifier.fillMaxWidth(),
            textStyle = TextStyle(fontSize = 32.sp),
            placeholder = { Text(text = "Title", fontSize = 12.sp) }
        )


        TextField(
            value = content, onValueChange = { content = it }, colors = colors,
            modifier = Modifier.fillMaxWidth(),
            minLines = 5,
            placeholder = { Text(text = "Content", fontSize = 12.sp) }
        )

        Row(modifier = Modifier.align(Alignment.End)) {
            Text(text = "Cancel", modifier = Modifier.padding(8.dp).clickable { onCancel() })
            Text(
                text = "Save",
                modifier = Modifier.padding(8.dp).clickable { onSave(Note(title, content)) })
        }
    }
}

@Composable
fun EmptyView() {
    Box(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.align(Alignment.Center)) {
            Image(
                painterResource(Res.drawable.rafiki),
                contentDescription = null,
                modifier = Modifier.size(200.dp)
            )
            Text(
                text = "Create Your First Note!",
                modifier = Modifier.align(Alignment.CenterHorizontally),
                fontSize = 20.sp
            )
        }
    }
}
