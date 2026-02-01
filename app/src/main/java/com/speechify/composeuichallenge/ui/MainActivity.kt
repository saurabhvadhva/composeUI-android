package com.speechify.composeuichallenge.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.speechify.composeuichallenge.ui.theme.ComposeUIChallengeTheme
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject
    lateinit var viewModel: ViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposeUIChallengeTheme {
                val route by viewModel.route.collectAsState()
                val scope = rememberCoroutineScope()

                LaunchedEffect(Unit) {
                    viewModel.getBooks()
                }

                when (val currentRoute = route) {
                    is ViewModel.Route.BookList -> BookListScreen(
                        items = currentRoute.bookList,
                        onSearchQueryChange = { search ->
                            scope.launch {
                                viewModel.searchBook(search)
                            }
                        },
                        onItemClick = { bookId ->
                            scope.launch {
                                viewModel.getBookDetails(bookId)
                            }
                        },
                        onBack = { finish() }
                    )

                    is ViewModel.Route.BookDetail -> BookDetailsScreen(
                        currentRoute.book,
                        onBack = {
                            scope.launch { viewModel.getBooks() }
                        })

                    ViewModel.Route.Loading -> ProgressBar()
                }
            }
        }
    }
}

@Composable
fun ProgressBar() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator(
            color = MaterialTheme.colorScheme.primary,
            strokeWidth = 4.dp
        )
    }
}
