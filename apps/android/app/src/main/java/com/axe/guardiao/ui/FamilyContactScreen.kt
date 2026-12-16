package com.axe.guardiao.ui
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.axe.guardiao.domain.*
import com.axe.guardiao.telephony.PhoneNormalizer
@Composable fun FamilyContactScreen(onSave:(FamilyContact)->Unit,onRemove:()->Unit,enabled:Boolean=true){
 var name by remember{mutableStateOf("")};var number by remember{mutableStateOf("")};var confirmed by remember{mutableStateOf(false)}
 var error by remember{mutableStateOf(false)}
 Column(Modifier.padding(16.dp)){
 AccessibleHeading("Contato familiar local")
 ConsentNotice()
 OutlinedTextField(name,{if(it.length<=80){name=it;confirmed=false}},label={Text("Nome")},enabled=enabled,modifier=Modifier.fillMaxWidth(),singleLine=true)
 OutlinedTextField(number,{if(it.length<=64){number=it;confirmed=false}},label={Text("Telefone com DDD")},enabled=enabled,modifier=Modifier.fillMaxWidth(),singleLine=true,keyboardOptions=androidx.compose.foundation.text.KeyboardOptions(keyboardType=androidx.compose.ui.text.input.KeyboardType.Phone))
 Row(Modifier.fillMaxWidth(),verticalAlignment=androidx.compose.ui.Alignment.CenterVertically){Checkbox(confirmed,{confirmed=it},enabled=enabled);Text("Autorizo guardar este contato neste aparelho para discagem manual.",modifier=Modifier.weight(1f))}
 Button(onClick={val n=PhoneNormalizer().normalize(number);val c=n?.let{newFamilyContact(name,it,confirmed)};error=c==null;if(c!=null)onSave(c)},enabled=confirmed && enabled,modifier=Modifier.fillMaxWidth().heightIn(min=72.dp)){Text("Salvar contato")}
 if(error)StatusText("Confira nome, telefone e autorização.")
 var confirmRemove by remember{mutableStateOf(false)}
 AccessibleButton("Remover contato",{confirmRemove=true},enabled)
 if(confirmRemove)AlertDialog(onDismissRequest={confirmRemove=false},title={Text("Remover contato?")},text={Text("A autorização local será revogada.")},confirmButton={TextButton(enabled=enabled,onClick={confirmRemove=false;onRemove()}){Text("Remover")}},dismissButton={TextButton(onClick={confirmRemove=false}){Text("Cancelar")}})
 }
}