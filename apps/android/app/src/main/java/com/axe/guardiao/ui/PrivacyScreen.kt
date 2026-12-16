package com.axe.guardiao.ui
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
@Composable fun PrivacyScreen(back: () -> Unit) {
    Column {
        Text("Privacidade")
        Text("O aplicativo não monitora mensagens privadas nem grava chamadas. Alertas familiares dependem de autorização e conexão.")
        Button(onClick = back) { Text("Voltar") }
    }
}
