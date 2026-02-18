package com.prashant.seekho_android_test.di

import android.content.Context
import androidx.room.Room
import com.prashant.seekho_android_test.data.local.AnimeDao
import com.prashant.seekho_android_test.data.local.Migrations
import com.prashant.seekho_android_test.data.local.SeekhoDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    private const val DB_NAME = "seekho.db"

    @Provides
    @Singleton
    fun provideDatabase(
        @ApplicationContext context: Context
    ): SeekhoDatabase = Room.databaseBuilder(
        context,
        SeekhoDatabase::class.java,
        DB_NAME
    ).addMigrations(
        Migrations.MIGRATION_1_2,
        Migrations.MIGRATION_2_3
    ).build()

    @Provides
    fun provideAnimeDao(db: SeekhoDatabase): AnimeDao = db.animeDao()
}
