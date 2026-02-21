package com.droid.ffdpboss.di

import com.droid.ffdpboss.auth.AuthViewModel
import com.droid.ffdpboss.auth.GithubViewModel
import com.droid.ffdpboss.data.DataPreferences
import com.droid.ffdpboss.viewmodel.GithubUserViewModel
import org.koin.android.ext.koin.androidApplication
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    viewModel {
        AuthViewModel(get(), get())
    }
    viewModel {
        GithubViewModel(get())
    }
    viewModel {
        GithubUserViewModel(get())
    }
    /*viewModel {
        GameScreenViewModel(get())
    }
    viewModel {
        HomeViewModel(get(), get())
    }
    */


    single<DataPreferences> { DataPreferences(androidApplication()) }

}
