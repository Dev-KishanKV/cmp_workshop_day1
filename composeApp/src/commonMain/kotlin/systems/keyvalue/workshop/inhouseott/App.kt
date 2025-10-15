package systems.keyvalue.workshop.inhouseott

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import org.jetbrains.compose.ui.tooling.preview.Preview

/**
 * MVVM Movie App with API Integration
 *
 * This app demonstrates a clean MVVM architecture using:
 * - MutableStateFlow for state management
 * - Repository pattern for data access
 * - Clean separation of concerns
 * - Real API integration with The Movie Database
 *
 * ARCHITECTURE:
 * - Data Layer: MovieData.kt (data models)
 * - Repository Layer: MovieRepository.kt (API calls)
 * - ViewModel Layer: MovieViewModel.kt (business logic & state)
 * - UI Layer: MovieApp.kt, MovieCard.kt, MovieGridScreen.kt, MovieDetailScreen.kt
 *
 * FEATURES:
 * - Fetches popular movies from TMDB API
 * - Displays movies in a responsive grid
 * - Detailed movie view with comprehensive information
 * - Loading states and error handling
 * - Clean Material3 design
 */

@Composable
@Preview
fun App() {
    MovieApp()
}
