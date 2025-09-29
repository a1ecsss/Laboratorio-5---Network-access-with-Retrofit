package com.uvg.lab6pokemon.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.uvg.lab6pokemon.data.PokemonRepository
import com.uvg.lab6pokemon.data.remote.PokemonDetail
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class DetailViewModel(private val repo: PokemonRepository): ViewModel() {

    private val _detail = MutableStateFlow<PokemonDetail?>(null)
    val detail: StateFlow<PokemonDetail?> = _detail

    fun load(name: String) = viewModelScope.launch {
        _detail.value = repo.detail(name)
    }
}
