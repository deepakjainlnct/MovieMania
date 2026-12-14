package com.deepak.moviemania.data.local

import com.deepak.moviemania.data.local.converters.Converters
import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.deepak.moviemania.data.local.dao.PokemonDao
import com.deepak.moviemania.data.local.entity.PokemonEntity


@Database(entities = [PokemonEntity::class], version = 1)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun pokemonDao(): PokemonDao
}
