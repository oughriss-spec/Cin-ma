package com.example.cinestream.data

import com.example.cinestream.BuildConfig
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface TmdbApi {
    @GET("trending/movie/week")
    suspend fun trending(@Query("language") lang: String = "fr-FR"): MovieResponse

    @GET("movie/popular")
    suspend fun popular(@Query("language") lang: String = "fr-FR"): MovieResponse

    @GET("movie/top_rated")
    suspend fun topRated(@Query("language") lang: String = "fr-FR"): MovieResponse

    @GET("movie/upcoming")
    suspend fun upcoming(@Query("language") lang: String = "fr-FR"): MovieResponse

    @GET("search/movie")
    suspend fun search(
        @Query("query") query: String,
        @Query("language") lang: String = "fr-FR"
    ): MovieResponse

    @GET("movie/{id}/videos")
    suspend fun videos(@Path("id") id: Int): VideoResponse
}

object Api {
    private val client = OkHttpClient.Builder()
        .addInterceptor { chain ->
            val url = chain.request().url.newBuilder()
                .addQueryParameter("api_key", BuildConfig.TMDB_API_KEY)
                .build()
            chain.proceed(chain.request().newBuilder().url(url).build())
        }
        .build()

    val service: TmdbApi = Retrofit.Builder()
        .baseUrl("https://api.themoviedb.org/3/")
        .client(client)
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(TmdbApi::class.java)
}
