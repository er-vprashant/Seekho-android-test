package com.prashant.seekho_android_test.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import com.prashant.seekho_android_test.data.local.entity.AnimeEntity
import com.prashant.seekho_android_test.data.local.entity.AnimeDetailEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface AnimeDao {
    @Query("SELECT * FROM top_anime ORDER BY score IS NULL, score DESC")
    fun getTopAnime(): Flow<List<AnimeEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTopAnime(items: List<AnimeEntity>)

    @Query("DELETE FROM top_anime")
    suspend fun deleteAllTopAnime()

    @Transaction
    suspend fun replaceTopAnime(items: List<AnimeEntity>) {
        deleteAllTopAnime()
        insertTopAnime(items)
    }

    @Query("SELECT * FROM anime_detail WHERE id = :id LIMIT 1")
    fun getAnimeDetailById(id: Int): Flow<AnimeDetailEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAnimeDetail(item: AnimeDetailEntity)
}
