package systems.keyvalue.workshop.inhouseott.repository

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.headers
import io.ktor.client.request.parameter
import systems.keyvalue.workshop.inhouseott.data.MovieResponse

class MovieRepository(private val httpClient: HttpClient) {
    
    companion object {
        private const val BASE_URL = "https://api.themoviedb.org/3"
        private const val API_KEY = "832f150a94495a0c79ca50c6103aad9d"
    }
    
    suspend fun getPopularMovies(
        language: String = "en-US",
        page: Int = 1
    ): Result<MovieResponse> {
        return try {
            val response = httpClient.get("$BASE_URL/movie/popular") {
                headers {
                    append("accept", "application/json")
                }
                parameter("api_key", API_KEY)
                parameter("language", language)
                parameter("page", page)
            }
            Result.success(response.body<MovieResponse>())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
}
