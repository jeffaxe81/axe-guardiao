package com.axe.guardiao.ui
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.axe.guardiao.domain.*
import com.axe.guardiao.telephony.PhoneNormalizer
@Composable fun FamilyContactScreen(onSave:(FamilyContact)->Unit,onRemove:()->Unit){
 var name by remember{mutableStateOf("")};var number by remember{mutableStateOf("")};var confirmed by remember{mutableStateOf(false)}
 var error by remember{mutableStateOf(false)}
 Column(Modifier.padding(16.dp)){
 AccessibleHeading("Contato familiar local")
 ConsentNotice()
 OutlinedTextField(name,{if(it.length<=80)name=it},label={Text("Nome")})
 OutlinedTextField(number,{if(it.length<=64)number=it},label={Text("Telefone com DDD")})
 Row{Checkbox(confirmed,{confirmed=it});Text("Autorizo guardar este contato neste aparelho para discagem manual.")}
 Button(onClick={val n=PhoneNormalizer().normalize(number);val c=n?.let{newFamilyContact(name,it,confirmed)};error=c==null;if(c!=null)onSave(c)},modifier=Modifier.heightIn(min=72.dp)){Text("Salvar contato")}
 if(error)StatusText("Confira nome, telefone e autorização.")
 Button(onClick=onRemove){Text("Remover contato")}
 }
}