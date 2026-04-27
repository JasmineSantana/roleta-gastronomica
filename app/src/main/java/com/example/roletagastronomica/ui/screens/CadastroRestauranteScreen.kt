package com.example.roletagastronomica.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
// Importante: Importe o R do seu projeto para a fonte funcionar
import com.example.roletagastronomica.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CadastroRestauranteScreen(
    onSalvarClick: (String, String, String) -> Unit,
    onVoltarClick: () -> Unit
) {
    var nome by remember { mutableStateOf("") }
    var tipoComida by remember { mutableStateOf("") }
    var precoMedio by remember { mutableStateOf("") }

    // Definição da Fonte (igual você fez na outra tela)
    val minhaFonte = androidx.compose.ui.text.font.FontFamily(
        androidx.compose.ui.text.font.Font(R.font.american_typewriter, FontWeight.Bold)
    )

    // Cores padronizadas
    val corFundoPapel = Color(0xFFF5F3EF) // Cor de fundo idêntica à Boas-vindas
    val corCampos = Color(0xFFA89F91)
    val corVinho = Color(0xFF8B1E3F)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(corFundoPapel)
            .padding(24.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top // Começa no topo igual a outra tela
        ) {
            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Adicionar\nRestaurante",
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center,
                fontSize = 30.sp,
                fontFamily = minhaFonte, // Aplicando sua tipologia
                fontWeight = FontWeight.Bold,
                color = corVinho
            )

            Spacer(modifier = Modifier.height(40.dp))

            // --- CAMPOS DE TEXTO ---

            Column(horizontalAlignment = Alignment.Start, modifier = Modifier.fillMaxWidth()) {
                Text("Nome *:", fontWeight = FontWeight.SemiBold, fontSize = 18.sp)
                TextField(
                    value = nome,
                    onValueChange = { if (it.length <= 20) nome = it },
                    modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                    placeholder = { Text("Ex: Mc Donalds", color = Color.White) },
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = corCampos,
                        unfocusedContainerColor = corCampos,
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent,
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White
                    ),
                    shape = RoundedCornerShape(50.dp)
                )

                Spacer(modifier = Modifier.height(15.dp))

                Text("Tipo de Comida:", fontWeight = FontWeight.SemiBold, fontSize = 18.sp)
                TextField(
                    value = tipoComida,
                    onValueChange = { if (it.length <= 20) tipoComida = it },
                    modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                    placeholder = { Text("Ex: Lanches", color = Color.White) },
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = corCampos,
                        unfocusedContainerColor = corCampos,
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent,
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White
                    ),
                    shape = RoundedCornerShape(50.dp)
                )

                Spacer(modifier = Modifier.height(15.dp))

                Text("Preço Médio:", fontWeight = FontWeight.SemiBold, fontSize = 18.sp)
                TextField(
                    value = precoMedio,
                    onValueChange = {
                        if (it.length <= 10 && it.all { char -> char.isDigit() || char == '.' || char == ',' }) {
                            precoMedio = it
                        }
                    },
                    modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                    placeholder = { Text("R$ 00,00", color = Color.White) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = corCampos,
                        unfocusedContainerColor = corCampos,
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent,
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White
                    ),
                    shape = RoundedCornerShape(50.dp)
                )
            }

            // O segredo para empurrar os botões para baixo igual à tela de boas-vindas
            Spacer(modifier = Modifier.weight(1f))

            // --- BOTÕES ---

            Button(
                onClick = { onSalvarClick(nome, tipoComida, precoMedio) },
                colors = ButtonDefaults.buttonColors(containerColor = corVinho),
                modifier = Modifier.fillMaxWidth().height(56.dp),
                shape = RoundedCornerShape(50.dp)
            ) {
                Text("Salvar", fontSize = 18.sp, color = Color.White)
            }

            Spacer(modifier = Modifier.height(15.dp))

            Button(
                onClick = onVoltarClick,
                colors = ButtonDefaults.buttonColors(containerColor = corCampos),
                modifier = Modifier.fillMaxWidth().height(56.dp),
                shape = RoundedCornerShape(50.dp)
            ) {
                Text("Voltar", fontSize = 18.sp, color = Color.White)
            }

            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun CadastroRestaurantePreview() {
    CadastroRestauranteScreen(onSalvarClick = { _, _, _ -> }, onVoltarClick = {})
}