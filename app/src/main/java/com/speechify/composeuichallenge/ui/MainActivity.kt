package com.speechify.composeuichallenge.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.lifecycle.viewmodel.compose.viewModel
import com.speechify.composeuichallenge.ui.screen.BooksList
import com.speechify.composeuichallenge.ui.theme.ComposeUIChallengeTheme
import com.speechify.composeuichallenge.viewmodel.BookViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val viewModel: BookViewModel by viewModels<BookViewModel>()


        setContent {
            ComposeUIChallengeTheme {
                MyApp()
            }
        }
    }

    @Composable
    private fun MyApp(viewModel: BookViewModel = viewModel()) {
        val books = viewModel.books.collectAsState()
        val query = viewModel.query.collectAsState()

        BooksList(books, query) {
            viewModel.setQuery(it)
        }
    }
}