package com.uvg.lab6pokemon.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.uvg.lab6pokemon.data.PokemonRepository
import com.uvg.lab6pokemon.data.remote.RetrofitClient

@Suppress("UNCHECKED_CAST")
class MainVMFactory: ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val repo = PokemonRepository(RetrofitClient.api)
        return MainViewModel(repo) as T
    }
}

@Suppress("UNCHECKED_CAST")
class DetailVMFactory: ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val repo = PokemonRepository(RetrofitClient.api)
        return DetailViewModel(repo) as T
    }
}
