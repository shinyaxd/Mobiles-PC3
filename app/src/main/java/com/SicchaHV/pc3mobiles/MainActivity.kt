package com.SicchaHV.pc3mobiles

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.SicchaHV.pc3mobiles.ui.theme.JazzBackground
import com.SicchaHV.pc3mobiles.ui.theme.JazzSurface
import com.SicchaHV.pc3mobiles.ui.theme.JazzText
import com.SicchaHV.pc3mobiles.ui.theme.PC3MOBILESTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PC3MOBILESTheme {
                Scaffold(modifier = Modifier.fillMaxSize(), containerColor = JazzBackground) { innerPadding ->
                    Surface(modifier = Modifier.padding(innerPadding),color = JazzBackground) {
                        BooksApp()
                    }
                }
            }
        }
    }
}

// CAPA DE IU

@Composable
fun BooksApp(viewModel: BooksViewModel = viewModel()) {
    when (val state = viewModel.booksUiState) {
        is BooksUiState.Loading -> {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        }
        is BooksUiState.Error -> {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("Error al cargar los libros. Revisa tu internet.")
            }
        }
        is BooksUiState.Success -> {
            BooksGridScreen(books = state.books)
        }
    }
}

@Composable
fun BooksGridScreen(books: List<BookItem>) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(2), // Así logramos la cuadrícula de 2 columnas de tu PDF
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(8.dp)
    ) {
        items(books) { book ->
            BookCard(book = book)
        }
    }
}

@Composable
fun BookCard(book: BookItem) {
    Card(
        modifier = Modifier
            .padding(8.dp)
            .fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = JazzSurface)
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            val imageUrl = book.volumeInfo.imageLinks?.thumbnail?.replace("http:", "https:")

            AsyncImage(
                model = imageUrl,
                contentDescription = book.volumeInfo.title,
                modifier = Modifier
                    .height(200.dp)
                    .fillMaxWidth(),
                contentScale = ContentScale.Crop
            )
            Text(
                text = book.volumeInfo.title,
                modifier = Modifier.padding(8.dp),
                maxLines = 2,
                style = MaterialTheme.typography.bodyMedium,
                color = JazzText
            )
        }
    }
}