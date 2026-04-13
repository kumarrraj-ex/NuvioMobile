package space.nuvioapp.rewrite.data.api

import retrofit2.http.GET
import retrofit2.http.Query
import space.nuvioapp.rewrite.data.model.Movie
import space.nuvioapp.rewrite.data.model.TmdbResponse

interface TmdbApi {

    @GET("3/trending/movie/day")
    suspend fun getTrendingMovies(
        @Query("api_key") apiKey: String
    ): TmdbResponse<Movie>

    @GET("3/movie/popular")
    suspend fun getPopularMovies(
        @Query("api_key") apiKey: String,
        @Query("page") page: Int = 1
    ): TmdbResponse<Movie>
}
