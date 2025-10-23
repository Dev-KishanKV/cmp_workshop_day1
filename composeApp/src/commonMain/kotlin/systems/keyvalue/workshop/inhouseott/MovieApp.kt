package systems.keyvalue.workshop.inhouseott

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import org.jetbrains.compose.ui.tooling.preview.Preview
import systems.keyvalue.workshop.inhouseott.repository.MovieRepository
import systems.keyvalue.workshop.inhouseott.ui.MovieDetailScreen
import systems.keyvalue.workshop.inhouseott.ui.MovieGridScreen
import systems.keyvalue.workshop.inhouseott.viewmodel.MovieViewModel

// Sealed class for navigation
sealed class Screen {
    object Grid : Screen()
    object Detail : Screen()
}

@Composable
@Preview
fun MovieApp() {
    // Create HTTP client with JSON serialization
    val httpClient = remember {
        HttpClient {
            install(ContentNegotiation) {
                json(Json {
                    ignoreUnknownKeys = true
                    isLenient = true
                    coerceInputValues = true
                    encodeDefaults = false
                })
            }
        }
    }
    
    // Create repository and view model
    val repository = remember { MovieRepository(httpClient) }
    val viewModel = remember { MovieViewModel(repository) }
    
    // Observe UI state
    val uiState by viewModel.uiState.collectAsState()
    
    // Navigation state
    var currentScreen by remember { mutableStateOf<Screen>(Screen.Grid) }
    
    MaterialTheme {
        Box(modifier = Modifier.fillMaxSize()) {
            when (currentScreen) {
                is Screen.Grid -> {
                    MovieGridScreen(
                        movies = uiState.movies,
                        isLoading = uiState.isLoading,
                        error = uiState.error,
                        onMovieClick = { movie ->
                            viewModel.selectMovie(movie)
                            currentScreen = Screen.Detail
                        },
                        onRetry = {
                            viewModel.retry()
                        }
                    )
                }
                is Screen.Detail -> {
                    uiState.selectedMovie?.let { movie ->
                        MovieDetailScreen(
                            movie = movie,
                            onBackClick = {
                                viewModel.clearSelectedMovie()
                                currentScreen = Screen.Grid
                            }
                        )
                    } ?: run {
                        // If no movie is selected, go back to grid
                        currentScreen = Screen.Grid
                    }
                }
            }
        }
    }
}
