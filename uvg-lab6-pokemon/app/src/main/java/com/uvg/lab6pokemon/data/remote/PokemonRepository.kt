package com.uvg.lab6pokemon.data

import com.uvg.lab6pokemon.data.remote.PokeApi
import com.uvg.lab6pokemon.data.remote.PokemonDetail
import com.uvg.lab6pokemon.data.remote.PokemonItem

class PokemonRepository(private val api: PokeApi) {
    suspend fun listFirst100(): List<PokemonItem> = api.getPokemonList().results
    suspend fun detail(name: String): PokemonDetail = api.getPokemonDetail(name)
}
