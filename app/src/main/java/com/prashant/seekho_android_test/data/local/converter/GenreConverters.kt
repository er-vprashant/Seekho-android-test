package com.prashant.seekho_android_test.data.local.converter

import androidx.room.TypeConverter

class GenreConverters {
    @TypeConverter
    fun fromGenres(genres: List<String>): String = genres.joinToString(separator = "|")

    @TypeConverter
    fun toGenres(value: String): List<String> {
        if (value.isBlank()) return emptyList()
        return value.split("|")
            .map { it.trim() }
            .filter { it.isNotBlank() }
    }
}
