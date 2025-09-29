package com.uvg.lab6pokemon.data.remote

// Respuesta del listado
data class PokemonListResponse(val results: List<PokemonItem>)

data class PokemonItem(
    val name: String,
    val url: String
)

// Detalle: solo lo necesario para 4 sprites
data class Sprites(
    val front_default: String?,
    val back_default: String?,
    val front_shiny: String?,
    val back_shiny: String?
)

data class PokemonDetail(
    val name: String,
    val sprites: Sprites
)
