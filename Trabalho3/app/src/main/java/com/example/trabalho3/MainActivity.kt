package com.example.trabalho3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.trabalho3.data.database.AppDatabase
import com.example.trabalho3.network.RetrofitClient
import com.example.trabalho3.repository.PessoaRepository
import com.example.trabalho3.ui.screens.PessoaScreen
import com.example.trabalho3.ui.theme.Trabalho3Theme
import com.example.trabalho3.viewmodel.PessoaViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val database = AppDatabase.getDatabase(applicationContext)
        val pessoaDao = database.pessoaDao()

        val repository = PessoaRepository(RetrofitClient.api, pessoaDao)

        val viewModel = PessoaViewModel(repository)
        
        setContent {
            Trabalho3Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    PessoaScreen(
                        viewModel = viewModel,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}
