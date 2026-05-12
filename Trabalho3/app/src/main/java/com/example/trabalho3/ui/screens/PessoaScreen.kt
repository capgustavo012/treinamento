package com.example.trabalho3.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.trabalho3.data.model.Pessoa
import com.example.trabalho3.ui.components.CommonTextField
import com.example.trabalho3.ui.components.CommonButton
import com.example.trabalho3.viewmodel.PessoaViewModel
import kotlin.collections.emptyList


@Composable
fun PessoaScreen(viewModel: PessoaViewModel, modifier: Modifier ) {
    Column(modifier.padding(16.dp)) {
        CommonTextField(viewModel.name, "NOME") { viewModel.name = it }
        CommonTextField(viewModel.email, "E-MAIL") { viewModel.email = it }
        CommonTextField(viewModel.telefone, "TELEFONE") { viewModel.telefone = it }
        CommonTextField(viewModel.dtNascimento, "DATA NASCIMENTO") { viewModel.dtNascimento = it }
        CommonTextField(viewModel.cep, "CEP") { viewModel.buscaCepChange(it) }
        CommonTextField(viewModel.logradouro, "LOGRADOURO") { viewModel.logradouro = it }
        CommonTextField(viewModel.bairro, "BAIRRO") { viewModel.bairro = it }
        CommonTextField(viewModel.numero, "NUMERO") { viewModel.numero = it }


        CommonButton(text = "SALVAR", onClick = { viewModel.save() })

        PessoaList(
            pessoas = viewModel.pessoaList.collectAsState(emptyList()).value,
            onDelete = { pessoa -> viewModel.delete(pessoa) }
        )
    }
}

@Composable
fun PessoaList(pessoas: List<Pessoa>, onDelete: (Pessoa) -> Unit) {
    LazyColumn {
        items(pessoas) { pessoa ->
            Card(modifier = Modifier.padding(vertical = 4.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "ID: ${pessoa.id}, Nome: ${pessoa.nome}, CEP: ${pessoa.cep}",
                        modifier = Modifier.weight(1f)
                    )
                    IconButton(onClick = { onDelete(pessoa) }) {
                        Icon(
                            imageVector = Icons.Default.Delete,
                            contentDescription = "Deletar"
                        )
                    }
                }
            }
        }
    }
}