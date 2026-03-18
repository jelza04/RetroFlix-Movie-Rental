package com.example.etemovie.data.local

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface RentalDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRental(rental: Rental)

    @Query("SELECT * FROM rentals ORDER BY id DESC")
    fun getAllRentals(): Flow<List<Rental>>

    @Query("UPDATE rentals SET days = :days WHERE id = :id")
    suspend fun updateRentalDays(id: Int, days: Int)

    @Delete
    suspend fun deleteRental(rental: Rental)
}
