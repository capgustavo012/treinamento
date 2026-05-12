package com.example.trabalho3.network

import com.example.trabalho3.data.model.Pessoa
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path


interface BuscaCep {

    @GET("{cep}/json/")
    suspend fun getCep(@Path("cep") cep: String): Response<Pessoa>

}