package com.speechify.composeuichallenge.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.speechify.composeuichallenge.ui.theme.ComposeUIChallengeTheme
import dagger.hilt.android.AndroidEntryPoint
import jakarta.inject.Inject

@AndroidEntryPoint
class MainActivity @Inject constructor(
    val viewModel: ViewModel
) : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposeUIChallengeTheme {
                val route by viewModel.route.collectAsState()

                LaunchedEffect(Unit) {
                    viewModel.getBooks()
                }

                when (route) {
                    is ViewModel.Route.BookList -> BookListScreen(
                        items = (route as ViewModel.Route.BookList)
                    )

                    is ViewModel.Route.BookDetail

                        -> BookDetailsScreen(route.)

                    ViewModel.Route.Loading -> ProgressBar()
                }
            }
        }
    }

    @Composable
    private fun Greeting(modifier: Modifier = Modifier) {
        Box(
            modifier = modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Replace me with actual UI",
                textAlign = TextAlign.Center
            )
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

    @Preview(showBackground = true)
    @Composable
    private fun GreetingPreview() {
        ComposeUIChallengeTheme {
            Greeting()
        }
    }
