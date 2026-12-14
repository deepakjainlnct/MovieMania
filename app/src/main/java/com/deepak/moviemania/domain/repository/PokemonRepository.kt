package com.deepak.moviemania.domain.repository

import com.deepak.moviemania.domain.model.Pokemon
import com.deepak.moviemania.utils.Resource
import kotlinx.coroutines.flow.Flow


interface PokemonRepository {
    fun getPokemon(): Flow<Resource<List<Pokemon>>>
    suspend fun getPokemonDetail(pokemonId: String): Pokemon?
    fun loadMorePokemon():Flow<Resource<List<Pokemon>>>
}
