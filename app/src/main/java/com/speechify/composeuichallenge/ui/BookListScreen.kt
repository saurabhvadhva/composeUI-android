package com.speechify.composeuichallenge.ui


import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.speechify.composeuichallenge.R
import com.speechify.composeuichallenge.data.Book
import com.speechify.composeuichallenge.ui.theme.ComposeUIChallengeTheme

@Composable
fun BookListScreen(
    items: List<Book>
) {
    var searchQuery by remember { mutableStateOf("") }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        //Search box
        TextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            label = { Text("Search for books...") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
        )

        Spacer(modifier = Modifier.padding(12.dp))

        val filteredItems = items.filter { it.name.contains(searchQuery, ignoreCase = true) }

        LazyColumn {
            items(filteredItems.size) { index ->
                val item = filteredItems[index]
                BookItem(item)
                Spacer(modifier = Modifier.padding(8.dp))
            }
        }
    }
}

@Composable
fun BookItem(book: Book) {
    Box(
        modifier = Modifier
            .fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Row(modifier = Modifier.fillMaxWidth()
            .height(120.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically) {
            Image(
                painter = painterResource(R.drawable.ic_launcher_background),
                contentDescription = null,
                modifier = Modifier.padding(8.dp)
            )
            Column(
                modifier = Modifier
                    .weight(1f)
            ) {
                Text(
                    text = book.name,
                    textAlign = TextAlign.Start
                )
                Spacer(modifier = Modifier.padding(2.dp))
                Text(
                    text = book.author,
                    textAlign = TextAlign.Start
                )
                Spacer(modifier = Modifier.padding(2.dp))
                Text(
                    text = "${book.rating}(${book.reviewCount})",
                    textAlign = TextAlign.Start
                )
            }

            Button(modifier = Modifier.padding(8.dp), onClick = {
                // Handle button click
                    //BookDetailsScreen(bookId = book.id)
            }) {
                Text(
                    text = "Details",
                    textAlign = TextAlign.Start
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun BookListScreenPreview() {
    ComposeUIChallengeTheme {
        BookListScreen(
            items = listOf(
                Book("testing", "testing", "testing", "testing", "testing", 2.2f, 123),
                Book("testing", "testing", "testing", "testing", "testing", 2.2f, 123),
                Book("testing", "testing", "testing", "testing", "testing", 2.2f, 123),
                Book("testing", "testing", "testing", "testing", "testing", 2.2f, 123)
            )
        )
    }
}