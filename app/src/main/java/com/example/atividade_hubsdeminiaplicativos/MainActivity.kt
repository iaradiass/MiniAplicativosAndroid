package com.example.atividade_hubsdeminiaplicativos


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

enum class Tela {
    MENU, CONTADOR, CONVERSOR, DADO
}

@Composable
fun TelaMenu(onNavegar: (Tela) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8FAFC))
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Hub de Exercícios Compose",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1E3A8A)
        )

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = { onNavegar(Tela.CONTADOR) },
            modifier = Modifier.fillMaxWidth(0.8f)
        ) {
            Text("1. Contador de Cliques")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = { onNavegar(Tela.CONVERSOR) },
            modifier = Modifier.fillMaxWidth(0.8f)
        ) {
            Text("2. Conversor de Temperatura")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = { onNavegar(Tela.DADO) },
            modifier = Modifier.fillMaxWidth(0.8f)
        ) {
            Text("3. Dado Virtual")
        }
    }
}

@Composable
fun TelaContador(onVoltar: () -> Unit) {
    var cliques by remember { mutableStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Contador de Cliques",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Cliques: $cliques",
            fontSize = 36.sp,
            color = Color(0xFF3B82F6)
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(onClick = { cliques++ }) {
            Text("Incrementar (+1)")
        }

        Spacer(modifier = Modifier.height(48.dp))

        OutlinedButton(onClick = onVoltar) {
            Text("Voltar ao Menu")
        }
    }
}

// STUBS EXIGIDOS PELO PROFESSOR
@Composable
fun TelaConversor(onVoltar: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Conversor em desenvolvimento")
        Button(onClick = onVoltar) {
            Text("Voltar ao Menu")
        }
    }
}

@Composable
fun TelaDado(onVoltar: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Dado Virtual em desenvolvimento")
        Button(onClick = onVoltar) {
            Text("Voltar ao Menu")
        }
    }
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            var telaAtual by remember { mutableStateOf(Tela.MENU) }

            when (telaAtual) {
                Tela.MENU ->
                    TelaMenu(onNavegar = { destino ->
                        telaAtual = destino
                    })

                Tela.CONTADOR ->
                    TelaContador(onVoltar = {
                        telaAtual = Tela.MENU
                    })

                Tela.CONVERSOR ->
                    TelaConversor(onVoltar = {
                        telaAtual = Tela.MENU
                    })

                Tela.DADO ->
                    TelaDado(onVoltar = {
                        telaAtual = Tela.MENU
                    })
            }
        }
    }