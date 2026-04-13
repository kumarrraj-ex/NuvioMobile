package space.nuvioapp.rewrite.ui.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import space.nuvioapp.rewrite.data.model.Movie
import space.nuvioapp.rewrite.data.repository.Result
import space.nuvioapp.rewrite.data.repository.TmdbRepository
import javax.inject.Inject

data class HomeUiState(
    val trendingMovies: List<Movie> = emptyList(),
    val popularMovies: List<Movie> = emptyList(),
    val isLoading: Boolean = true,
    val error: String? = null
)

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: TmdbRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        loadData()
    }

    fun loadData() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)

            var trendingResult: List<Movie> = emptyList()
            var popularResult: List<Movie> = emptyList()
            var errorMsg: String? = null

            // In a real scenario we'd do a Zip or async await, keeping it sequential/simple here
            repository.getTrendingMovies().collect { result ->
                when (result) {
                    is Result.Success -> trendingResult = result.data
                    is Result.Error -> errorMsg = result.exception.message
                    Result.Loading -> {}
                }
            }

            repository.getPopularMovies().collect { result ->
                when (result) {
                    is Result.Success -> popularResult = result.data
                    is Result.Error -> errorMsg = result.exception.message
                    Result.Loading -> {}
                }
            }

            _uiState.value = _uiState.value.copy(
                trendingMovies = trendingResult,
                popularMovies = popularResult,
                isLoading = false,
                error = errorMsg
            )
        }
    }
}
