package com.example.trabalho3.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.google.gson.annotations.SerializedName

@Entity(tableName = "pessoas")
data class Pessoa(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val nome: String = "",

    val email: String = "",

    val telefone: String = "",

    val dtNascimento: String = "",

    val cep: String = "",

    val bairro: String = "",

    val logradouro: String = "",

    val numero: String = "",
)
