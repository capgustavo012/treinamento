package com.example.trabalho3.service

import com.example.trabalho3.data.model.Pessoa
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface PessoaService {

    @GET("pessoas")
    suspend fun getPessoa(): List<Pessoa>

    @POST("pessoas")
    suspend fun addPessoa(@Body pessoa: Pessoa): Pessoa

    @DELETE("pessoas/{id}")
    suspend fun removePessoa(@Path("id") id: Int)

}