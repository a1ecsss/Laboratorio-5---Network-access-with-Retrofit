package com.uvg.lab6pokemon.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.uvg.lab6pokemon.data.PokemonRepository
import com.uvg.lab6pokemon.data.remote.PokemonItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class MainViewModel(private val repo: PokemonRepository): ViewModel() {

    private val _list = MutableStateFlow<List<PokemonItem>>(emptyList())
    val list: StateFlow<List<PokemonItem>> = _list

    private val _loading = MutableStateFlow(true)
    val loading: StateFlow<Boolean> = _loading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    init { fetch() }

    private fun fetch() = viewModelScope.launch {
        try {
            _loading.value = true
            _list.value = repo.listFirst100()
            _error.value = null
        } catch (e: Exception) {
            _error.value = e.message
        } finally {
            _loading.value = false
        }
    }
}
