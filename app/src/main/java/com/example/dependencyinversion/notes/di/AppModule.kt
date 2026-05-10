package com.example.dependencyinversion.notes.di

import android.content.Context.MODE_PRIVATE
import android.content.SharedPreferences
import com.example.dependencyinversion.notes.core.auth.TokenProvider
import com.example.dependencyinversion.notes.core.auth.TokenProviderImpl
import com.example.dependencyinversion.notes.core.data.HttpClientFactory
import com.example.dependencyinversion.notes.data.repository.NotesRepositoryImpl
import com.example.dependencyinversion.notes.data.useCase.NotesUseCase
import com.example.dependencyinversion.notes.data.useCase.NotesUseCaseImpl
import com.example.dependencyinversion.notes.domain.repository.NotesRepository
import com.example.dependencyinversion.notes.presentation.notes_screen.NotesViewModel
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val appModule = module {

    //Shared Preferences
    single <SharedPreferences>{
        androidContext().getSharedPreferences("prefs" , MODE_PRIVATE)
    }

    //Token Provider
    single <TokenProvider>{ TokenProviderImpl(get()) }

    //HttpClient
    single { HttpClientFactory.create(get()) }

    //useCase
    single <NotesUseCase>{ NotesUseCaseImpl(get()) }

    //Repository
    single<NotesRepository> { NotesRepositoryImpl(get()) }

    //viewModel
    viewModelOf(::NotesViewModel)

}