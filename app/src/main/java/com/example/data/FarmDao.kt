package com.example.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface FarmDao {
    @Query("SELECT * FROM farm_diary ORDER BY id DESC")
    fun getAllDiaryEntries(): Flow<List<FarmDiaryEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertEntry(entry: FarmDiaryEntity)

    @Update
    suspend fun updateEntry(entry: FarmDiaryEntity)

    @Delete
    suspend fun deleteEntry(entry: FarmDiaryEntity)
}
