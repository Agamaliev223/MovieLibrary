package com.skorovnavi.movie_library.di

import android.content.Context
import androidx.room.Room
import com.skorovnavi.movie_library.data.cache.FilterPreferencesDataStore
import com.skorovnavi.movie_library.data.cache.NotificationPreferencesDataStore
import com.skorovnavi.movie_library.data.cache.ProfilePreferencesDataStore
import com.skorovnavi.movie_library.data.local.MoviesDao
import com.skorovnavi.movie_library.data.local.MoviesDatabase
import com.skorovnavi.movie_library.data.remote.KinopoiskApi
import com.skorovnavi.movie_library.data.remote.NetworkModule.retrofit
import com.skorovnavi.movie_library.data.repository.FavoritesRepositoryImpl
import com.skorovnavi.movie_library.data.repository.FilterRepositoryImpl
import com.skorovnavi.movie_library.data.repository.MockData
import com.skorovnavi.movie_library.data.repository.MoviesRepositoryImpl
import com.skorovnavi.movie_library.data.repository.NotificationPopupRepositoryImpl
import com.skorovnavi.movie_library.data.repository.ProfileRepositoryImpl
import com.skorovnavi.movie_library.domain.repository.FavoritesRepository
import com.skorovnavi.movie_library.domain.repository.FilterRepository
import com.skorovnavi.movie_library.domain.repository.MoviesRepository
import com.skorovnavi.movie_library.domain.repository.NotificationPopupRepository
import com.skorovnavi.movie_library.domain.repository.ProfileRepository
import com.skorovnavi.movie_library.managers.AlarmPlanner
import kotlinx.coroutines.Dispatchers

interface AppContainer {
    val mockData: MockData
    val moviesRepository: MoviesRepository
    val favoritesRepository: FavoritesRepository
    val filterRepository: FilterRepository
    val profileRepository: ProfileRepository
    val notificationPopupRepository: NotificationPopupRepository
    val database: MoviesDatabase
    val alarmPlanner: AlarmPlanner
    val moviesDao: MoviesDao
}

class AppDataContainer(context: Context) : AppContainer {

    override val mockData: MockData = MockData()

    override val moviesRepository: MoviesRepository = MoviesRepositoryImpl(
        api = retrofit.create(KinopoiskApi::class.java),
        dispatcher = Dispatchers.IO
    )

    override val filterRepository: FilterRepository = FilterRepositoryImpl(
        dataStore = FilterPreferencesDataStore(context = context)
    )

    override val database: MoviesDatabase by lazy {
        Room.databaseBuilder(
            context.applicationContext,
            MoviesDatabase::class.java,
            "movies_cache"
        ).build()
    }

    override val moviesDao: MoviesDao by lazy {
        database.moviesDao()
    }

    override val favoritesRepository: FavoritesRepository = FavoritesRepositoryImpl(
        dao = moviesDao
    )

    override val profileRepository: ProfileRepository = ProfileRepositoryImpl(
        dataStore = ProfilePreferencesDataStore(context = context),
    )

    override val notificationPopupRepository: NotificationPopupRepository =
        NotificationPopupRepositoryImpl(prefs = NotificationPreferencesDataStore(context = context))

    override val alarmPlanner: AlarmPlanner = AlarmPlanner(appContext = context)
}