package com.prashant.seekho_android_test.ui.detail

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.prashant.seekho_android_test.ui.common.UiText
import com.prashant.seekho_android_test.ui.common.ResultState
import com.prashant.seekho_android_test.ui.common.VideoPlayer

@Composable
fun AnimeDetailScreen(
    state: AnimeDetailUiState,
    onRetry: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        when (val result = state.detail) {
            is ResultState.Loading -> {
                Row {
                    CircularProgressIndicator()
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(text = "Loading...")
                }
            }

            is ResultState.Error -> {
                val message = when (val msg = result.message) {
                    is UiText.Dynamic -> msg.value
                    else -> msg.toString()
                }
                Text(text = message)
                Spacer(modifier = Modifier.height(8.dp))
                Button(onClick = onRetry) {
                    Text(text = "Retry")
                }
            }

            is ResultState.Success -> {
                val detail = result.data
                if (detail == null) {
                    Text(text = "No data")
                    return
                }

                val trailerUrl = detail.trailerUrl
                val isPlayableTrailer = trailerUrl != null && isDirectPlayableVideoUrl(trailerUrl)
                if (isPlayableTrailer) {
                    VideoPlayer(
                        url = trailerUrl!!,
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(16f / 9f)
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                } else if (detail.imageUrl != null) {
                    AsyncImage(
                        model = detail.imageUrl,
                        contentDescription = detail.title,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(16f / 9f)
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                }

                Text(
                    text = detail.title,
                    style = MaterialTheme.typography.headlineSmall,
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(8.dp))

                if (detail.genres.isNotEmpty()) {
                    LazyRow {
                        items(detail.genres) { genre ->
                            AssistChip(
                                onClick = {},
                                label = { Text(text = genre) },
                                colors = AssistChipDefaults.assistChipColors()
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                        }
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                }

                Text(
                    text = "Rating: ${detail.score?.toString() ?: "-"}  Episodes: ${detail.episodes?.toString() ?: "-"}",
                    style = MaterialTheme.typography.bodyMedium
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = detail.synopsis?.takeIf { it.isNotBlank() } ?: "No synopsis",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}

private fun isDirectPlayableVideoUrl(url: String): Boolean {
    val lower = url.lowercase()
    return lower.endsWith(".mp4") || lower.endsWith(".m3u8")
}
