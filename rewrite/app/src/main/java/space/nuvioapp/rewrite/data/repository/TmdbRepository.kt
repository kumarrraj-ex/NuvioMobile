package space.nuvioapp.rewrite.data.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import space.nuvioapp.rewrite.BuildConfig
import space.nuvioapp.rewrite.data.api.TmdbApi
import space.nuvioapp.rewrite.data.model.Movie
import javax.inject.Inject
import javax.inject.Singleton

sealed class Result<out T> {
    data class Success<out T>(val data: T) : Result<T>()
    data class Error(val exception: Exception) : Result<Nothing>()
    object Loading : Result<Nothing>()
}

@Singleton
class TmdbRepository @Inject constructor(
    private val api: TmdbApi
) {
    // In a real app, you would fetch the key from secure storage if not hardcoded,
    // but the memory rule states:
    // "TMDB and OMDB keys must be accessed via environment variables... or the asynchronous tmdbService.getApiKey()"
    // For scaffolding, we use BuildConfig which is driven by gradle.properties/env.
    private val apiKey = BuildConfig.TMDB_API_KEY

    fun getTrendingMovies(): Flow<Result<List<Movie>>> = flow {
        emit(Result.Loading)
        try {
            val response = api.getTrendingMovies(apiKey)
            emit(Result.Success(response.results))
        } catch (e: Exception) {
            emit(Result.Error(e))
        }
    }

    fun getPopularMovies(page: Int = 1): Flow<Result<List<Movie>>> = flow {
        emit(Result.Loading)
        try {
            val response = api.getPopularMovies(apiKey, page)
            emit(Result.Success(response.results))
        } catch (e: Exception) {
            emit(Result.Error(e))
        }
    }
}
