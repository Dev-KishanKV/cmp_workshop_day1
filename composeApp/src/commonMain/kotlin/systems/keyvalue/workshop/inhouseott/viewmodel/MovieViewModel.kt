package systems.keyvalue.workshop.inhouseott.viewmodel

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import systems.keyvalue.workshop.inhouseott.data.Movie
import systems.keyvalue.workshop.inhouseott.repository.MovieRepository

class MovieViewModel(private val repository: MovieRepository) {
    
    private val viewModelScope = CoroutineScope(SupervisorJob() + Dispatchers.Main)
    
    // UI State
    data class UiState(
        val movies: List<Movie> = emptyList(),
        val isLoading: Boolean = false,
        val error: String? = null,
        val selectedMovie: Movie? = null
    )
    
    private val _uiState = MutableStateFlow(UiState())
    val uiState: StateFlow<UiState> = _uiState.asStateFlow()
    
    init {
        loadMovies()
    }
    
    private fun loadMovies() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            
            repository.getPopularMovies()
                .onSuccess { movieResponse ->
                    _uiState.value = _uiState.value.copy(
                        movies = movieResponse.results,
                        isLoading = false
                    )
                }
                .onFailure { exception ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = exception.message ?: "Failed to load movies"
                    )
                }
        }
    }
    
    
    fun selectMovie(movie: Movie) {
        _uiState.value = _uiState.value.copy(selectedMovie = movie)
    }
    
    fun clearSelectedMovie() {
        _uiState.value = _uiState.value.copy(selectedMovie = null)
    }
    
    fun retry() {
        loadMovies()
    }
    
    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }
}
