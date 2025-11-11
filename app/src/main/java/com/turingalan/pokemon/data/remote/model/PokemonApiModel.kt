package com.turingalan.pokemon.data.remote.model

import com.turingalan.pokemon.data.model.Pokemon

data class PokemonListRemote(
    val results:List<PokemonListItemRemote>,
)

data class PokemonListItemRemote(
    val name: String,
    val url: String,
)

data class PokemonRemote (
    val id: Long,
    val name: String,
    val sprites: PokemonSprites
)

data class PokemonSprites(
    val front_default: String,
)