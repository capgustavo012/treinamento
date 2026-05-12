package com.example.trabalho3.repository

import com.example.trabalho3.data.dao.PessoaDao
import com.example.trabalho3.data.model.Pessoa
import com.example.trabalho3.network.BuscaCep

class PessoaRepository(private val api: BuscaCep, private val dao: PessoaDao) {

    suspend fun insert(pessoa: Pessoa) = dao.insert(pessoa)

    suspend fun delete(pessoa: Pessoa) = dao.deleteById(pessoa.id)

    fun getAll() = dao.getAll()

    suspend fun fetchAddress(cep: String) = api.getCep(cep)
   
}