package systems.keyvalue.workshop.inhouseott.data

import kotlinx.serialization.Serializable

@Serializable
data class MovieResponse(
    val page: Int,
    val results: List<Movie>,
    val total_pages: Int,
    val total_results: Int
)

@Serializable
data class Movie(
    val adult: Boolean,
    val backdrop_path: String?,
    val genre_ids: List<Int>,
    val id: Int,
    val original_language: String,
    val original_title: String,
    val overview: String,
    val popularity: Double,
    val poster_path: String?,
    val release_date: String,
    val title: String,
    val video: Boolean,
    val vote_average: Double,
    val vote_count: Int
) {
    val posterUrl: String
        get() = if (poster_path != null) {
            "https://image.tmdb.org/t/p/w500$poster_path"
        } else {
            ""
        }
    
    val backdropUrl: String
        get() = if (backdrop_path != null) {
            "https://image.tmdb.org/t/p/w1280$backdrop_path"
        } else {
            ""
        }
}

