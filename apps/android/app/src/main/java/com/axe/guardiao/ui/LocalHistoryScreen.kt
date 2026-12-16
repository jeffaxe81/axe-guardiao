package com.axe.guardiao.ui
import androidx.compose.runtime.*
import androidx.compose.foundation.layout.Column
import com.axe.guardiao.domain.*
import com.axe.guardiao.storage.LocalEventPrivacy
import kotlinx.coroutines.*
@Composable fun LocalHistoryScreen(repository:suspend ()->LocalEventPrivacy){
 var page by remember{mutableStateOf(emptyList<ProtectionEvent>())}
 var ended by remember{mutableStateOf(false)}
 var busy by remember{mutableStateOf(false)}
 var status by remember{mutableStateOf("Consulte os registros locais. Nenhum envio remoto confirmado.")}
 val scope=rememberCoroutineScope()
 fun load(after:ProtectionEvent?){
  if(busy)return
  busy=true
  status="Consultando registros locais…"
  scope.launch{
   try{
    val next=withContext(Dispatchers.IO){repository().history(20,after?.createdAtMillis,after?.id)}
    if(after!=null && next.isEmpty()){ended=true;status="Fim do histórico.";return@launch}
    page=next
    ended=next.size<20
    status=if(page.isEmpty())"Nenhum registro nesta página." else "Registros nesta página: ${page.size}."
   }catch(e:CancellationException){throw e}catch(_:Exception){page=emptyList();status="Histórico indisponível."}finally{busy=false}
  }
 }
 Column{
 AccessibleHeading("Histórico local")
 AccessibleButton("Consultar início",{load(null)},!busy)
 StatusText(status)
 page.forEach{event->
  val label=when(event.kind){EventKind.HELP->"Pedido de ajuda";EventKind.WELLBEING->"Registro de bem-estar";EventKind.FRAUD_WARNING->"Aviso de fraude"}
  androidx.compose.material3.Text(label+" — "+java.text.DateFormat.getDateTimeInstance().format(java.util.Date(event.createdAtMillis)),fontSize=androidx.compose.ui.unit.TextUnit(24f,androidx.compose.ui.unit.TextUnitType.Sp))
 }
 AccessibleButton("Próxima página",{page.lastOrNull()?.let{load(it)}},!busy && !ended && page.size==20)
 }
}
