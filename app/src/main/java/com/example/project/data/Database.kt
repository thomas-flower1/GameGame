package com.example.project.data

import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.RoomDatabase

@Entity(tableName = "saving")
data class Saving(
    @PrimaryKey val key: String,
    val value: Int
)

@Dao
interface SavingDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun save(saving: Saving)

    @Query("SELECT value FROM saving WHERE `key` = :key")
    suspend fun get(key: String): Int?
}

@Database(entities = [Saving::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun savingDao(): SavingDao
}