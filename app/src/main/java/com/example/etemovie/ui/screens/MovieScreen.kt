package com.example.etemovie.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.etemovie.ui.components.MovieCard
import com.example.etemovie.ui.theme.RetroYellow
import com.example.etemovie.viewmodel.MovieUiState
import com.example.etemovie.viewmodel.MovieViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MovieScreen(
    viewModel: MovieViewModel,
    onNavigateToDetails: (Int) -> Unit,
    onNavigateToRentals: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()
    val rentals by viewModel.rentals.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("RetroFlix") },
                actions = {
                    Box(modifier = Modifier.padding(end = 8.dp)) {
                        IconButton(onClick = onNavigateToRentals) {
                            Icon(
                                imageVector = Icons.Default.ShoppingCart,
                                contentDescription = "View Cart",
                                tint = RetroYellow
                            )
                        }
                        if (rentals.isNotEmpty()) {
                            Badge(
                                modifier = Modifier.align(Alignment.TopEnd),
                                containerColor = RetroYellow,
                                contentColor = MaterialTheme.colorScheme.onPrimary
                            ) {
                                Text(rentals.size.toString())
                            }
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface,
                    titleContentColor = RetroYellow
                )
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            when (val state = uiState) {
                is MovieUiState.Loading -> {
                    CircularProgressIndicator(
                        modifier = Modifier.align(Alignment.Center),
                        color = RetroYellow
                    )
                }
                is MovieUiState.Success -> {
                    LazyVerticalGrid(
                        columns = GridCells.Fixed(2),
                        contentPadding = PaddingValues(16.dp),
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        items(state.movies) { movie ->
                            val isRented = rentals.any { it.movieId == movie.id }
                            MovieCard(
                                movie = movie,
                                isRented = isRented,
                                onCardClick = { onNavigateToDetails(movie.id) },
                                onRentClick = { viewModel.rentMovie(movie) }
                            )
                        }
                    }
                }
                is MovieUiState.Error -> {
                    Column(
                        modifier = Modifier.align(Alignment.Center),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "Error: ${state.message}",
                            color = MaterialTheme.colorScheme.error
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Button(onClick = { viewModel.fetchMovies() }) {
                            Text("Retry")
                        }
                    }
                }
            }
        }
    }
}
