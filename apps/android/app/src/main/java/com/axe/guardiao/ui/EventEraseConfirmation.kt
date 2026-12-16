package com.axe.guardiao.ui
import androidx.compose.material3.*
import androidx.compose.runtime.*
@Composable fun EventEraseConfirmation(onErase:()->Unit,enabled:Boolean=true){
 var confirm by remember{mutableStateOf(false)}
 AccessibleButton("Excluir registros locais",{confirm=true},enabled)
 if(confirm)AlertDialog(onDismissRequest={confirm=false},title={Text("Excluir registros?")},text={Text("Os eventos locais serão excluídos, inclusive pedidos de ajuda registrados. Esta ação não pode ser desfeita. Nenhum alerta remoto será enviado.")},confirmButton={TextButton(enabled=enabled,onClick={confirm=false;onErase()}){Text("Excluir")}},dismissButton={TextButton(onClick={confirm=false}){Text("Cancelar")}})
}