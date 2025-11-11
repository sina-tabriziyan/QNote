package com.sina.qnote

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.*
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.sina.qnote.data.db.NoteDatabase
import com.sina.qnote.feature.auth.signin.SignInScreen
import com.sina.qnote.feature.auth.signup.SignupScreen
import com.sina.qnote.feature.home.HomeScreen
import com.sina.qnote.ui.QuickNotesAppTheme
import org.jetbrains.compose.ui.tooling.preview.Preview

@OptIn(ExperimentalMaterial3Api::class)
@Composable
@Preview
fun App(database: NoteDatabase) {


    QuickNotesAppTheme {
        val navController = rememberNavController()
        NavHost(navController, startDestination = "home") {
            composable("home") {
                HomeScreen(database,navController)
            }
            composable ("signup"){
                SignupScreen(navController)
            }

            composable ("signin"){
                SignInScreen(navController)
            }
        }
    }
}

