//package com.physiocare.app.ui.theme.login
//
//import androidx.activity.compose.setContent
//import androidx.compose.foundation.background
//import androidx.compose.foundation.layout.*
//import androidx.compose.foundation.shape.RoundedCornerShape
//import androidx.compose.material3.*
//import androidx.compose.runtime.*
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.unit.dp
//import androidx.compose.ui.unit.sp
//import androidx.compose.ui.text.font.FontWeight
//import androidx.compose.ui.text.input.PasswordVisualTransformation
//import com.physiocare.app.ui.theme.GreenSoft
//import com.physiocare.app.ui.theme.agendamento.AgendamentoScreen
//
//@Composable
//fun LoginScreen() {
//
//    var email by remember { mutableStateOf("") }
//    var senha by remember { mutableStateOf("") }
//
//    Column(
//        modifier = Modifier
//            .fillMaxSize()
//            .background(GreenSoft)
//            .padding(24.dp),
//        verticalArrangement = Arrangement.Center,
//        horizontalAlignment = Alignment.CenterHorizontally
//    ) {
//
//        // Título
//        Text(
//            text = "PhysioCare",
//            fontSize = 28.sp,
//            fontWeight = FontWeight.Bold
//        )
//
//        Spacer(modifier = Modifier.height(32.dp))
//
//        // Campo de Email
//        OutlinedTextField(
//            value = email,
//            onValueChange = { email = it },
//            label = { Text("Email") },
//            modifier = Modifier.fillMaxWidth(),
//            shape = RoundedCornerShape(12.dp)
//        )
//
//        Spacer(modifier = Modifier.height(16.dp))
//
//        // Campo de Senha
//        OutlinedTextField(
//            value = senha,
//            onValueChange = { senha = it },
//            label = { Text("Senha") },
//            modifier = Modifier.fillMaxWidth(),
//            shape = RoundedCornerShape(12.dp),
//            visualTransformation = PasswordVisualTransformation()
//        )
//
//        Spacer(modifier = Modifier.height(24.dp))
//
//        // Botão Login
//        Button(
//            onClick = {
//
//                    AgendamentoScreen()
//
//                      },
//            modifier = Modifier.fillMaxWidth()
//        ) {
//            Text("Entrar")
//        }
//
//        Spacer(modifier = Modifier.height(16.dp))
//
//        // Texto auxiliar
//        Text(
//            text = "Esqueceu a senha?",
//            fontSize = 12.sp
//        )
//    }
//}

package com.physiocare.app.ui.theme.login

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import com.physiocare.app.ui.theme.GreenSoft

@Composable
fun LoginScreen(
    onLoginSuccess: () -> Unit
) {

    var email by remember { mutableStateOf("") }
    var senha by remember { mutableStateOf("") }

    var erroEmail by remember { mutableStateOf(false) }
    var erroSenha by remember { mutableStateOf(false) }

    fun validar(): Boolean {
        erroEmail = !email.contains("@")
        erroSenha = !(senha.any { it.isLetter() } && senha.any { it.isDigit() })

        return !erroEmail && !erroSenha
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(GreenSoft)
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "PhysioCare",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(32.dp))

        // EMAIL
        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") },
            isError = erroEmail,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp)
        )

        if (erroEmail) {
            Text("Email inválido", color = MaterialTheme.colorScheme.error, fontSize = 12.sp)
        }

        Spacer(modifier = Modifier.height(16.dp))

        // SENHA
        OutlinedTextField(
            value = senha,
            onValueChange = { senha = it },
            label = { Text("Senha") },
            isError = erroSenha,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            visualTransformation = PasswordVisualTransformation()
        )

        if (erroSenha) {
            Text("Senha deve ter letra e número", color = MaterialTheme.colorScheme.error, fontSize = 12.sp)
        }

        Spacer(modifier = Modifier.height(24.dp))

        // BOTÃO LOGIN
        Button(
            onClick = {
                if (validar()) {
                    onLoginSuccess()
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Entrar")
        }

        Spacer(modifier = Modifier.height(12.dp))

        // BOTÃO GOOGLE (VISUAL)
        OutlinedButton(
            onClick = {
                onLoginSuccess()
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Entrar com Google")
        }
    }
}