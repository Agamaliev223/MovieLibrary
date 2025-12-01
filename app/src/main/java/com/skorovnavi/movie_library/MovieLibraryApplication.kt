package com.skorovnavi.movie_library

import android.app.Application
import androidx.lifecycle.ViewModelProvider
import com.skorovnavi.movie_library.di.AppContainer
import com.skorovnavi.movie_library.di.AppDataContainer
import com.skorovnavi.movie_library.di.AppViewModelProvider

class MovieLibraryApplication : Application() {
    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = AppDataContainer(this)
    }
}