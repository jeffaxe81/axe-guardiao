package com.axe.guardiao.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun HomeScreen(onCallFamily: () -> Unit, onHelp: () -> Unit, onWellbeing: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.spacedBy(20.dp)) {
        Text("AXE Guardião", fontSize = 32.sp)
        Button(onClick = onCallFamily, modifier = Modifier.fillMaxWidth().heightIn(min = 72.dp)) {
            Text("Ligar para família", fontSize = 28.sp)
        }
        Button(onClick = onHelp, modifier = Modifier.fillMaxWidth().heightIn(min = 72.dp)) {
            Text("Preciso de ajuda", fontSize = 28.sp)
        }
        Button(onClick = onWellbeing, modifier = Modifier.fillMaxWidth().heightIn(min = 72.dp)) {
            Text("Estou bem", fontSize = 28.sp)
        }
        Text("Alertas dependem da conexão e das permissões do aparelho.", fontSize = 18.sp)
    }
}
