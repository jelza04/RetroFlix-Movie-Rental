package com.example.etemovie.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.etemovie.data.local.Rental
import com.example.etemovie.data.local.RetroFlixDatabase
import com.example.etemovie.data.remote.Movie
import com.example.etemovie.data.repository.MovieRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import com.example.etemovie.worker.RentalWorker
import kotlinx.coroutines.flow.collectLatest

sealed class MovieUiState {
    object Loading : MovieUiState()
    data class Success(val movies: List<Movie>) : MovieUiState()
    data class Error(val message: String) : MovieUiState()
}

class MovieViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: MovieRepository

    private val _uiState = MutableStateFlow<MovieUiState>(MovieUiState.Loading)
    val uiState: StateFlow<MovieUiState> = _uiState.asStateFlow()

    private val _rentals = MutableStateFlow<List<Rental>>(emptyList())
    val rentals: StateFlow<List<Rental>> = _rentals.asStateFlow()

    init {
        val dao = RetroFlixDatabase.getDatabase(application).rentalDao()
        repository = MovieRepository(dao)
        fetchMovies()
        observeRentals()
    }

    fun fetchMovies() {
        _uiState.value = MovieUiState.Loading
        viewModelScope.launch {
            try {
                val movies = repository.fetchMovies()
                _uiState.value = MovieUiState.Success(movies)
            } catch (e: Exception) {
                _uiState.value = MovieUiState.Error(e.message ?: "Unknown error")
            }
        }
    }

    private fun observeRentals() {
        viewModelScope.launch {
            repository.getAllRentals().collectLatest { list ->
                _rentals.value = list
                if (list.isNotEmpty()) {
                    RentalWorker.showNotification(getApplication(), list.size)
                }
            }
        }
    }

    fun rentMovie(movie: Movie) {
        viewModelScope.launch {
            // Avoid duplicates by checking existing rentals
            val alreadyRented = _rentals.value.any { it.movieId == movie.id }
            if (!alreadyRented) {
                repository.insertRental(
                    Rental(
                        movieId = movie.id,
                        title = movie.title,
                        posterUrl = movie.posterUrl,
                        rating = movie.rating,
                        days = 1,
                        pricePerDay = 2.99
                    )
                )
            }
        }
    }

    fun increaseRentalDays(rental: Rental) {
        viewModelScope.launch {
            repository.updateRentalDays(rental.id, rental.days + 1)
        }
    }

    fun decreaseRentalDays(rental: Rental) {
        if (rental.days > 1) {
            viewModelScope.launch {
                repository.updateRentalDays(rental.id, rental.days - 1)
            }
        }
    }

    fun deleteRental(rental: Rental) {
        viewModelScope.launch {
            repository.deleteRental(rental)
        }
    }
}
