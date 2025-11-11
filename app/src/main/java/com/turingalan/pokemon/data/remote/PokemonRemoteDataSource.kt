package com.turingalan.pokemon.data.remote

import com.turingalan.pokemon.data.model.Pokemon
import com.turingalan.pokemon.data.remote.model.PokemonRemote
import javax.inject.Inject

class PokemonRemoteDataSource
@Inject constructor(
    private val api: PokemonApi
): PokemonDataSource{
    override suspend fun readAll(): List<Pokemon> {

       //return api.readAll().isSuccessful?
        val response = api.readAll()
        val finalList = mutableListOf<Pokemon>()
        return if (response.isSuccessful) {
            val body = response.body()!!
            for (result in body.results) {
                val remotePokemon = readOne(result.name)
                remotePokemon?.let {
                    finalList.add(it)
                }
            }
            finalList
        } else {
            listOf<Pokemon>()
        }
    }

    override suspend fun readOne(id: Long): Pokemon? {
        val response = api.readOne(id)
        return if (response.isSuccessful) {
            response.body()!!.toExternal()
        } else {
            null
        }
    }

    private suspend fun readOne(name: String): Pokemon? {
        val response = api.readOne(name)
        return if (response.isSuccessful) {
            response.body()!!.toExternal()
        } else {
            null
        }
    }
}

fun PokemonRemote.toExternal(): Pokemon {
    return Pokemon(
        id = this.id,
        name = this.name,
        spriteId = this.sprites.front_default,
        artworkId = -1
    )
}