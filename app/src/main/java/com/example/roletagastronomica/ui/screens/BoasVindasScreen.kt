package com.example.roletagastronomica.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
// Importe o tema para acessar a tipografia
import com.example.roletagastronomica.ui.theme.RoletaGastronomicaTheme

@Composable
fun BoasVindasScreen(
    onAdicionarClick: () -> Unit, // Ajustado para não precisar passar parâmetros vazios
    onSortearClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F3EF))
            .padding(24.dp)
            .fillMaxSize()
            .background(Color(0xFFF5F3EF))
            .padding(24.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top
        ) {
            
            Spacer(modifier = Modifier.height(50.dp))

            Text(
                text = "Bem vindo a \n" +
                        "Roleta Gastronômica",
                textAlign = TextAlign.Center,
                // AQUI APLICAMOS A NOVA FONTE ATRAVÉS DO TEMA
                style = MaterialTheme.typography.titleLarge,
                fontSize = 30.sp,
                color = Color(0xFF8B1E3F) // A cor definida aqui sobrescreve a do tema, se necessário
            )

            Spacer(modifier = Modifier.height(100.dp))
            Text(
                text = "Venha se divertir nesse aplicativo divertido e prático criado para ajudar você a decidir onde almoçar sem complicações.",
                textAlign = TextAlign.Center, // Adicionado para centralizar o texto
                fontSize = 20.sp,
                fontWeight = FontWeight.Light,
                color = Color.Black
            )

            Spacer(modifier = Modifier.height(100.dp)) // Aumentei o espaço para os botões

            // Botão Adicionar
            Button(
                onClick = onAdicionarClick, // Corrigido o lambda
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFA89F91)),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
            ) {
                Text("+ ADICIONAR RESTAURANTE", fontSize = 16.sp)
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Botão Sortear
            Button( // Mudei para Button para manter consistência com a cor de fundo
                onClick = onSortearClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF8B1E3F))
            ) {
                Text("SORTEAR", fontSize = 16.sp, color = Color.White)
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun BoasVindasPreview() {
    // Envolvemos o preview com o tema para que a fonte seja carregada
    RoletaGastronomicaTheme {
        BoasVindasScreen(onAdicionarClick = {}, onSortearClick = {})
    }
}
