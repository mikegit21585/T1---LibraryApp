package com.example.libraryapp.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.libraryapp.R
import com.example.libraryapp.models.books
//import coil.compose.AsyncImage
import com.example.libraryapp.ui.theme.LibraryAppTheme



@Composable
fun BookDetailScreen(
    innerPadding: PaddingValues,
    bookId: Int
) {

    val book = books.firstOrNull { book -> book.id == bookId }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFEDE7DC))
    ) {
        Column {

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(350.dp)
                    .background(
                        Color(0xFF6F8F7B),
                        shape = RoundedCornerShape(
                            bottomStart = 40.dp
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {

                Column(horizontalAlignment = Alignment.CenterHorizontally) {

                    Spacer(modifier = Modifier.height(30.dp))

                    AsyncImage(
                        model = R.drawable.don_quijote,
                        contentDescription = book?.title,
                        modifier = Modifier
                            .height(200.dp)
                            .width(130.dp)
                    )

                    Text(
                        text = book?.title ?: "",
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = book?.author ?: "",
                        fontWeight = FontWeight.Normal,
                        color = Color.White
                    )
                }
            }
        }
    }
}

@Preview
@Composable
fun BookDetailScreenPreview() {
    LibraryAppTheme {
        BookDetailScreen(
            innerPadding = PaddingValues(0.dp),
            bookId = 1
        )
    }
}

