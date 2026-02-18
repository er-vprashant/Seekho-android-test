package com.prashant.seekho_android_test.data.local

import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

object Migrations {
    val MIGRATION_1_2 = object : Migration(1, 2) {
        override fun migrate(db: SupportSQLiteDatabase) {
            db.execSQL(
                """
                CREATE TABLE IF NOT EXISTS top_anime (
                    id INTEGER NOT NULL,
                    title TEXT NOT NULL,
                    imageUrl TEXT,
                    score REAL,
                    episodes INTEGER,
                    PRIMARY KEY(id)
                )
                """.trimIndent()
            )

            db.execSQL(
                """
                CREATE TABLE IF NOT EXISTS anime_detail (
                    id INTEGER NOT NULL,
                    title TEXT NOT NULL,
                    imageUrl TEXT,
                    score REAL,
                    episodes INTEGER,
                    synopsis TEXT,
                    genres TEXT NOT NULL,
                    PRIMARY KEY(id)
                )
                """.trimIndent()
            )

            db.execSQL("CREATE INDEX IF NOT EXISTS index_top_anime_score ON top_anime(score)")

            // Old schema table was `anime` (single table for everything). It's safe to drop here.
            db.execSQL("DROP TABLE IF EXISTS anime")
        }
    }

    val MIGRATION_2_3 = object : Migration(2, 3) {
        override fun migrate(db: SupportSQLiteDatabase) {
            db.execSQL("ALTER TABLE anime_detail ADD COLUMN trailerUrl TEXT")
        }
    }
}
