package com.physiocare.app.ui.theme.agendamento

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.foundation.shape.RoundedCornerShape
import com.physiocare.app.ui.theme.GreenSoft

@Composable
fun AgendamentoScreen() {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(GreenSoft)
            .padding(16.dp)
    ) {

        // Título
        Text(
            text = "Agendar Consulta",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Card de saudação
        Card(
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = "Usuário",
                    modifier = Modifier.size(40.dp)
                )

                Spacer(modifier = Modifier.width(8.dp))

                Column {
                    Text(
                        text = "Olá, João!",
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Escolha sua próxima sessão",
                        fontSize = 12.sp
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Serviço
        Text("1. Selecione o Serviço:")

        Spacer(modifier = Modifier.height(8.dp))

        Card(
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "Fisioterapia Esportiva",
                modifier = Modifier.padding(12.dp)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Data
        Text("2. Escolha uma Data:")

        Spacer(modifier = Modifier.height(8.dp))

        Card(
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "15 Maio 2026",
                modifier = Modifier.padding(16.dp)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Horários
        Text("3. Selecione o Horário:")

        Spacer(modifier = Modifier.height(8.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            listOf("09:00", "10:00", "11:00").forEach { horario ->
                Button(
                    onClick = {},
                    modifier = Modifier
                        .padding(4.dp)
                        .weight(1f)
                ) {
                    Text(horario)
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Botão confirmar
        Button(
            onClick = {},
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Confirmar Agendamento")
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Texto informativo
        Text(
            text = "Seu agendamento será sincronizado com o Google Calendar.",
            fontSize = 12.sp
        )
    }
}

//package com.physiocare.app.ui.theme.agendamento
//
//import androidx.compose.foundation.background
//import androidx.compose.foundation.layout.*
//import androidx.compose.material3.*
//import androidx.compose.runtime.Composable
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.unit.dp
//import androidx.compose.ui.unit.sp
//import androidx.compose.ui.text.font.FontWeight
//import com.physiocare.app.ui.theme.GreenSoft
//
//@Composable
//fun AgendamentoScreen() {
//
//    Column(
//        modifier = Modifier
//            .fillMaxSize()
//            .background(GreenSoft)
//            .padding(16.dp)
//    ) {
//
//        Text(
//            text = "Tela de Agendamento",
//            fontSize = 22.sp,
//            fontWeight = FontWeight.Bold
//        )
//    }
//}