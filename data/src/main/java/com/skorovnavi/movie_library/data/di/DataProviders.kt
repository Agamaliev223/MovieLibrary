package com.skorovnavi.movie_library.data.di

import com.skorovnavi.movie_library.data.remote.KinopoiskApi
import com.skorovnavi.movie_library.data.di.NetworkModule
import com.skorovnavi.movie_library.data.repository.MoviesRepositoryImpl
import com.skorovnavi.movie_library.domain.repository.MoviesRepository
import kotlinx.coroutines.Dispatchers

object DataProviders {

    fun provideMovieRepository(apiKey: String): MoviesRepository {
        val network = NetworkModule(apiKey)
        val api = network.retrofit.create(KinopoiskApi::class.java)

        return MoviesRepositoryImpl(api, Dispatchers.IO)
    }
}