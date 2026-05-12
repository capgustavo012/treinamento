package com.example.trabalho3.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.trabalho3.data.model.Pessoa
import com.example.trabalho3.repository.PessoaRepository
import kotlinx.coroutines.launch

class PessoaViewModel(private val repository: PessoaRepository) : ViewModel() {

    var name by mutableStateOf("")
    var email by mutableStateOf("")
    var telefone by mutableStateOf("")
    var dtNascimento by mutableStateOf("")
    var cep by mutableStateOf("")
    var bairro by mutableStateOf("")
    var logradouro by mutableStateOf("")
    var numero by mutableStateOf("")


    val pessoaList = repository.getAll()

    fun buscaCepChange(newCep: String) {
        cep = newCep
        val cepLimpo = newCep.replace("-", "").replace(" ", "")
        if (cepLimpo.length == 8) {
            fetchCep(cepLimpo)
        }
    }

    private fun fetchCep(newCep: String) {
        viewModelScope.launch {
                val response = repository.fetchAddress(newCep)
                if (response.isSuccessful) {
                    response.body()?.let { address ->
                            logradouro = address.logradouro
                            bairro = address.bairro
                    }
                }
        }
    }

    fun save() {
        viewModelScope.launch {
            repository.insert(
                Pessoa(
                    nome = name,
                    email = email,
                    telefone = telefone,
                    dtNascimento = dtNascimento,
                    cep = cep,
                    bairro = bairro,
                    logradouro = logradouro,
                    numero = numero,
                )
            )

            clearFields()
        }
    }

    fun delete(pessoa: Pessoa){
        viewModelScope.launch {
            repository.delete(pessoa)
            clearFields()
        }
    }

    private fun clearFields() {
        name = ""
        email = ""
        telefone = ""
        dtNascimento = ""
        cep = ""
        bairro = ""
        logradouro = ""
        numero = ""
    }
}
