package com.example.roletagastronomica.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.roletagastronomica.R

@Composable
fun ListaRestauranteScreen(
    restaurantes: List<String>,
    onAdicionarClick: () -> Unit,
    onSortearClick: () -> Unit,
    onDeletarClick: (String) -> Unit,
    onDetalhesClick: (String) -> Unit
) {
    // Definição da Fonte
    val minhaFonte = androidx.compose.ui.text.font.FontFamily(
        androidx.compose.ui.text.font.Font(R.font.american_typewriter, FontWeight.Bold)
    )

    // Cores padronizadas
    val corFundoPapel = Color(0xFFF5F3EF)
    val corCampos = Color(0xFFA89F91)
    val corVinho = Color(0xFF8B1E3F)
    val corAzulCiano = Color(0xFF87CEFA)
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(corFundoPapel)
            .padding(24.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(20.dp))

            // Título sem fundo e na cor vinho (igual ao Cadastro)
            Text(
                text = "Lista de\nRestaurantes",
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center,
                fontSize = 30.sp,
                fontFamily = minhaFonte, // Aplicando sua tipologia
                fontWeight = FontWeight.Bold,
                color = corVinho
            )

            Spacer(modifier = Modifier.height(70.dp))

            // Lista de Restaurantes
            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(restaurantes) { restaurante ->
                    RestauranteItem(
                        nome = restaurante,
                        corCampos = corCampos,
                        onDeletar = { onDeletarClick(restaurante) },
                        onDetalhes = { onDetalhesClick(restaurante) }
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // --- BOTÕES INFERIORES ---

            Button(
                onClick = onAdicionarClick,
                colors = ButtonDefaults.buttonColors(containerColor = corCampos),
                modifier = Modifier.fillMaxWidth().height(56.dp),
                shape = RoundedCornerShape(50.dp)
            ) {
                Text(
                    text = "+ Adicionar Restaurante",
                    fontSize = 18.sp,
                    fontFamily = minhaFonte,
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(15.dp))

            Button(
                onClick = onSortearClick,
                colors = ButtonDefaults.buttonColors(containerColor = corVinho),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(50.dp)
            ) {
                Text(
                    text = "Sortear Restaurante",
                    fontSize = 18.sp,
                    fontFamily = minhaFonte,
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}

@Composable
fun RestauranteItem(
    nome: String,
    corCampos: Color,
    onDeletar: () -> Unit,
    onDetalhes: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Nome do restaurante em uma cápsula
        Surface(
            color = corCampos,
            shape = RoundedCornerShape(50.dp),
            modifier = Modifier.weight(1f).height(50.dp)
        ) {
            Box(contentAlignment = Alignment.CenterStart, modifier = Modifier.padding(horizontal = 20.dp)) {
                Text(
                    text = nome,
                    color = Color.White,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }

        Spacer(modifier = Modifier.width(8.dp))

        // Ícone de Detalhes (Informação)
        IconButton(onClick = onDetalhes) {
            Icon(
                imageVector = Icons.Default.Info,
                contentDescription = "Detalhes",
                tint = Color.Blue,
                modifier = Modifier.size(30.dp)
            )
        }

        // Ícone de Deletar (Lixeira)
        IconButton(onClick = onDeletar) {
            Icon(
                imageVector = Icons.Default.Delete,
                contentDescription = "Deletar",
                tint = Color.Red, // Vermelho suave
                modifier = Modifier.size(30.dp)
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ListaRestaurantePreview() {
    val listaMock = listOf("Zezinho", "Pedrinho", "Mc Donalds")
    ListaRestauranteScreen(
        restaurantes = listaMock,
        onAdicionarClick = {},
        onSortearClick = {},
        onDeletarClick = {},
        onDetalhesClick = {}
    )
}
