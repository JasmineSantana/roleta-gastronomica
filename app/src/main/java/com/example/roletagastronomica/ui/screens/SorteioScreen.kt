package com.example.roletagastronomica.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.roletagastronomica.R

@Composable
fun SorteioScreen(
    onGirarClick: () -> Unit
) {
    // Definição da Fonte
    val minhaFonte = androidx.compose.ui.text.font.FontFamily(
        androidx.compose.ui.text.font.Font(R.font.american_typewriter, FontWeight.Bold)
    )

    // Cores padronizadas
    val corFundoPapel = Color(0xFFF5F3EF)
    val corVinho = Color(0xFF8B1E3F)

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

            // Título
            Text(
                text = "Sortear",
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center,
                fontSize = 32.sp,
                fontFamily = minhaFonte,
                fontWeight = FontWeight.Bold,
                color = corVinho
            )

            // Espaço para centralizar a roleta
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.logo_roleta),
                    contentDescription = "Roleta",
                    modifier = Modifier.size(290.dp)
                )
            }

            // Botão Inferior
            Button(
                onClick = onGirarClick,
                colors = ButtonDefaults.buttonColors(containerColor = corVinho),
                modifier = Modifier
                    .fillMaxWidth(0.9f)
                    .height(60.dp),
                shape = RoundedCornerShape(50.dp)
            ) {
                Text(
                    text = "Girar a Roleta",
                    fontSize = 20.sp,
                    fontFamily = minhaFonte,
                    color = Color.White
                )
            }
            
            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun SorteioPreview() {
    SorteioScreen(onGirarClick = {})
}
