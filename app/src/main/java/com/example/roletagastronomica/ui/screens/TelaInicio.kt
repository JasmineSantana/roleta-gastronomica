package com.example.roletagastronomica.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.contentColorFor
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.roletagastronomica.R

@Composable
fun TelaInicio(onIniciarClick: () -> Unit) {
    Box(
        modifier = Modifier.fillMaxSize()
            .background(Color(0xFFF5F3EF))
    ) {
        // 1. A Imagem centralizada e com tamanho reduzido
        Image(
            painter = painterResource(id = R.drawable.logo_roleta),
            contentDescription = "Logo Roleta Gastronômica",
            modifier = Modifier
                .fillMaxWidth(0.9f) // Define que a imagem terá 90% da largura da tela
                .align(Alignment.Center), // Centraliza a imagem no meio da tela
            contentScale = ContentScale.Fit // Garante que a imagem caiba sem cortes
        )

        // 2. O Botão posicionado na parte inferior
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = 80.dp), // Aumentei um pouco o distanciamento do fundo
            verticalArrangement = Arrangement.Bottom,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Button(
                onClick = onIniciarClick,
                colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF8B1E3F),
                contentColor = Color.White
                ),
                modifier = Modifier
                    .fillMaxWidth(0.7f)
                    .height(56.dp)
            ) {
                Text(
                    text = "INICIAR",
                    fontSize = 18.sp
                )
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun TelaInicioPreview() {
    TelaInicio(onIniciarClick = {})
}
