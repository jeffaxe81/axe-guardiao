package com.axe.guardiao
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import com.axe.guardiao.ui.HomeScreen
import com.axe.guardiao.ui.StatusText
import com.axe.guardiao.ui.PrivacyScreen
import com.axe.guardiao.navigation.GuardiaoNav
import androidx.compose.material3.Button
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                var status by remember { mutableStateOf("Proteção ainda não configurada.") }
                GuardiaoNav(home = { openPrivacy ->
                androidx.compose.foundation.layout.Column {
                    StatusText(status)
                    Button(onClick = openPrivacy) { Text("Privacidade") }
                    HomeScreen(
                        onCallFamily = { status = "Cadastre um contato autorizado antes de ligar." },
                        onHelp = { status = "Alerta não enviado. Utilize o telefone para solicitar ajuda." },
                        onWellbeing = { status = "Confirmação não enviada: serviço indisponível." }
                    )
                }
                }, privacy = { back -> PrivacyScreen(back) })
            }
        }
    }
}
