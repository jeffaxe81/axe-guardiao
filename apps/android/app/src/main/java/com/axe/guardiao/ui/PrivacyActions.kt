package com.axe.guardiao.ui
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.*
import androidx.compose.runtime.*
@Composable fun PrivacyActions(onRemoveContact:()->Unit,enabled:Boolean=true){
 var confirm by remember{mutableStateOf(false)}
 Column{
 AccessibleHeading("Privacidade")
 ConsentNotice()
 AccessibleButton("Revogar autorização e remover contato",{confirm=true},enabled)
 StatusText("Você também pode excluir os eventos locais. A exclusão remota não está disponível.")
 }
 if(confirm)AlertDialog(onDismissRequest={confirm=false},title={Text("Remover contato?")},text={Text("O contato local será removido e sua autorização revogada.")},confirmButton={TextButton(enabled=enabled,onClick={confirm=false;onRemoveContact()}){Text("Remover")}},dismissButton={TextButton(onClick={confirm=false}){Text("Cancelar")}})
}
