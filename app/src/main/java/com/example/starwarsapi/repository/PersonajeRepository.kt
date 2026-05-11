package com.example.starwarsapi.repository

import com.example.starwarsapi.api.RetrofitClient
import com.example.starwarsapi.model.Personaje

class PersonajeRepository {

    suspend fun obtenerPersonajes():
            List<Personaje> {

        return RetrofitClient
            .api
            .obtenerPersonajes()
            .results
    }
}