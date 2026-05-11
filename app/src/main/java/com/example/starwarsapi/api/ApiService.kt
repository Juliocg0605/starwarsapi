package com.example.starwarsapi.api

import com.example.starwarsapi.model.RespuestaAPI

interface ApiService {

    @GET("api/people/")
    suspend fun obtenerPersonajes(): RespuestaAPI
}