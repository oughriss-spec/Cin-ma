package com.example.cinestream.data

data class MovieResponse(val results: List<Movie> = emptyList())

data class Movie(
    val id: Int,
    val title: String? = null,
    val overview: String? = null,
    val poster_path: String? = null,
    val backdrop_path: String? = null,
    val vote_average: Double? = null,
    val release_date: String? = null
) {
    val posterUrl get() = poster_path?.let { "https://image.tmdb.org/t/p/w500$it" }
    val backdropUrl get() = (backdrop_path ?: poster_path)?.let { "https://image.tmdb.org/t/p/w780$it" }
    val year get() = release_date?.take(4).orEmpty()
}

data class VideoResponse(val results: List<Video> = emptyList())
data class Video(val key: String, val site: String, val type: String)
