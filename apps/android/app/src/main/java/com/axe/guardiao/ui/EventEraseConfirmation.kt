package com.axe.guardiao.ui
import androidx.compose.material3.*
import androidx.compose.runtime.*
@Composable fun EventEraseConfirmation(onErase:()->Unit){
 var confirm by remember{mutableStateOf(false)}
 AccessibleButton("Excluir registros locais",{confirm=true})
 if(confirm)AlertDialog(onDismissRequest={confirm=false},title={Text("Excluir registros?")},text={Text("Os registros locais serão removidos. Nenhum alerta remoto será enviado.")},confirmButton={TextButton(onClick={confirm=false;onErase()}){Text("Excluir")}},dismissButton={TextButton(onClick={confirm=false}){Text("Cancelar")}})
}