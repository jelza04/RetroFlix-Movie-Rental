package com.example.etemovie.data.repository

import android.util.Log
import com.example.etemovie.data.local.Rental
import com.example.etemovie.data.local.RentalDao
import com.example.etemovie.data.remote.Movie
import com.example.etemovie.data.remote.RetrofitInstance
import kotlinx.coroutines.flow.Flow

class MovieRepository(private val rentalDao: RentalDao) {

    // ─── API ─────────────────────────────────────────────────────────────────

    suspend fun fetchMovies(): List<Movie> {
        return try {
            RetrofitInstance.api.getMovies()
        } catch (e: Exception) {
            Log.w("MovieRepository", "API failed, using fallback: ${e.message}")
            getFallbackMovies()
        }
    }

    private fun getFallbackMovies(): List<Movie> = listOf(
        Movie(1, "Neon Predator",       "https://picsum.photos/seed/neon1/300/450",   8.4, "In a rain-soaked futuristic metropolis, a cyber-enhanced hunter tracks a rogue AI through the neon-lit underworld."),
        Movie(2, "Cyber Requiem",       "https://picsum.photos/seed/cyber2/300/450",  7.9, "A classical pianist discovers their digital ghost is haunted by long-forgotten code in this techno-thriller."),
        Movie(3, "Dark Frequency",      "https://picsum.photos/seed/dark3/300/450",   8.1, "When an illegal radio station starts broadcasing signals from the future, the DJ must stop a timeline collapse."),
        Movie(4, "Pulse Protocol",      "https://picsum.photos/seed/pulse4/300/450",  7.5, "A high-stakes heist crew infiltrates a server farm where memories are traded like currency."),
        Movie(5, "Grid Phantom",        "https://picsum.photos/seed/grid5/300/450",   8.7, "The ultimate hacker mystery about a ghost in the system that's rewriting reality itself."),
        Movie(6, "Voltage Zero",        "https://picsum.photos/seed/volt6/300/450",   7.2, "Survival action in a city powered by human bio-electricity. One man holds the spark to freedom."),
        Movie(7, "RetroWave Killer",    "https://picsum.photos/seed/retro7/300/450",  9.0, "An 80s detective is pulled into a 21st-century VR game involving a series of impossible neon murders."),
        Movie(8, "Static Override",     "https://picsum.photos/seed/static8/300/450", 6.8, "The world wakes up to total digital silence. A team of engineers must reboot the global network."),
        Movie(9, "Binary Sunset",       "https://picsum.photos/seed/bin9/300/450",    8.3, "A philosophical journey on a desert planet where the only inhabitants are obsolete service droids."),
        Movie(10, "Laser Canyon",       "https://picsum.photos/seed/laser10/300/450", 7.6, "High-octane racing through a canyon carved by laser-drills on a colonized moon.")
    )

    // ─── Room ────────────────────────────────────────────────────────────────

    fun getAllRentals(): Flow<List<Rental>> = rentalDao.getAllRentals()

    suspend fun insertRental(rental: Rental) = rentalDao.insertRental(rental)

    suspend fun updateRentalDays(id: Int, days: Int) = rentalDao.updateRentalDays(id, days)

    suspend fun deleteRental(rental: Rental) = rentalDao.deleteRental(rental)
}
