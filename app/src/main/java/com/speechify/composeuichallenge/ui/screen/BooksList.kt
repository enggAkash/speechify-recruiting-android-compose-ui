package com.speechify.composeuichallenge.ui.screen

import android.text.Spanned
import android.text.SpannedString
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CornerSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.unit.dp
import androidx.core.text.HtmlCompat
import androidx.core.text.toHtml
import coil3.compose.rememberAsyncImagePainter
import com.speechify.composeuichallenge.data.Book

@Composable
fun BooksList(
    books: State<List<Book>>,
    query: State<String>,
    onQueryChanged: (String) -> Unit = {}
) {

    Scaffold() { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
        ) {
            OutlinedTextField(
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.CenterHorizontally),
                value = query.value,
                onValueChange = onQueryChanged,
                label = {
                    Text("Search books by name")
                }
            )

            LazyColumn(
                modifier = Modifier
                    .padding(5.dp)
                    .fillMaxWidth()
            ) {
                items(books.value) { book ->
                    Card(
                        modifier = Modifier
                            .padding(horizontal = 10.dp, vertical = 5.dp)
                            .height(120.dp)
                            .fillMaxWidth(),
                        shape = RoundedCornerShape(CornerSize(10.dp))
                    ) {

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth().animateItem()
                        ) {
                            Image(
                                rememberAsyncImagePainter(book.imageUrl),
                                contentDescription = "Book Image",
                                modifier = Modifier.aspectRatio((4 / 3).toFloat()),
                            )

                            Column() {
                                Text(book.name, style = MaterialTheme.typography.titleMedium)
                                Text(
                                    "By ${book.author}",
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            }
                        }

                    }
                }

            }
        }

    }

}