package com.axe.guardiao.ui
import androidx.compose.runtime.*
import androidx.compose.material3.*
import androidx.compose.ui.platform.LocalContext
import com.axe.guardiao.telephony.dialEmergency
@Composable fun HelpGuidance(){
 val context=LocalContext.current
 var show by remember{mutableStateOf(false)}
 var status by remember{mutableStateOf("")}
 StatusText("Em perigo imediato, ligue ao serviço adequado. Registrar ajuda aqui não envia alertas nem realiza ligações.")
 AccessibleButton("Emergências no Brasil",{show=true})
 if(status.isNotEmpty())StatusText(status)
 if(show)AlertDialog(onDismissRequest={show=false},title={Text("Escolha o serviço")},text={
 androidx.compose.foundation.layout.Column{
 listOf("190" to "Polícia","192" to "SAMU","193" to "Bombeiros").forEach{(number,label)->
 AccessibleButton("$label — $number",{show=false;status=if(dialEmergency(context,number))"Discador aberto. Confirme a ligação." else "Abra o telefone e disque $number."})
 }
 }
 },confirmButton={TextButton(onClick={show=false}){Text("Cancelar")}})
}
