package com.axe.guardiao
import android.os.Bundle
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.ui.NavDisplay
import com.axe.guardiao.navigation.Route
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.ui.Modifier
import com.axe.guardiao.ui.*
import com.axe.guardiao.domain.*
import com.axe.guardiao.storage.LocalFamilyRepository
import com.axe.guardiao.telephony.dialFamily
import com.axe.guardiao.message.sharedText
import dagger.hilt.android.AndroidEntryPoint
import dagger.Lazy
import javax.inject.Inject
import kotlinx.coroutines.*
@AndroidEntryPoint
class MainActivity:ComponentActivity(){
 @Inject lateinit var processor:Lazy<EventProcessor>
 @Inject lateinit var family:Lazy<LocalFamilyRepository>
 @Inject lateinit var eventPrivacy:Lazy<com.axe.guardiao.storage.LocalEventPrivacy>
 override fun onCreate(savedInstanceState:Bundle?){
 super.onCreate(savedInstanceState)
 com.axe.guardiao.security.protectScreen(this)
 val shared=sharedText(intent)
 intent.removeExtra(android.content.Intent.EXTRA_TEXT)
 intent.clipData=null
 setContent{MaterialTheme{
 var status by remember{mutableStateOf("Modo local. Nenhum alerta remoto disponível.")}
 var busy by remember{mutableStateOf(false)}
 var savedRoute by rememberSaveable{mutableStateOf(Route.HOME.name)}
 val stack=remember{mutableStateListOf(Route.HOME).apply{if(shared!=null)add(Route.SHARE) else {val restored=runCatching{Route.valueOf(savedRoute)}.getOrDefault(Route.HOME);val safe=com.axe.guardiao.navigation.restorableRoute(restored);if(safe!=Route.HOME)add(safe)}}}
 SideEffect{savedRoute=com.axe.guardiao.navigation.restorableRoute(stack.last()).name}
 fun navigate(route:Route){if(stack.last()!=route){while(stack.size>1)stack.removeAt(stack.lastIndex);if(route!=Route.HOME)stack.add(route)}}
 fun home(){while(stack.size>1)stack.removeAt(stack.lastIndex)}
 var payload by remember{mutableStateOf(shared.orEmpty())}
 val scope=rememberCoroutineScope()
 fun action(block:suspend ()->String){if(busy)return;busy=true;scope.launch{try{status=block()}catch(e:CancellationException){throw e}catch(_:Exception){status="Operação indisponível. Nenhum alerta enviado."}finally{busy=false}}}
 fun record(kind:EventKind)=action{withContext(Dispatchers.IO){processor.get().enqueue(kind)};localEventStatus(true)}
 fun remove()=action{withContext(Dispatchers.IO){family.get().remove()};contactRemovalNotice()}
 Column{
 StatusText(status)
 NavDisplay(modifier=Modifier.weight(1f),backStack=stack,onBack={if(stack.size>1){home();payload=""}},entryProvider={route->NavEntry(route){Column(Modifier.fillMaxSize()) {
 if(route!=Route.HOME && route!=Route.CAMERA)AccessibleButton("Voltar",{home();payload=""})
 when(route){
 Route.SHARE->ShareReview({navigate(Route.ANALYSIS)},{payload="";home()})
 Route.ANALYSIS->AnalysisScreen(payload)
 Route.CAMERA->Box(Modifier.weight(1f)){QrScanPage({payload="";home()},{payload=it;navigate(Route.ANALYSIS)})}
 Route.FAMILY_SETUP->Column(Modifier.verticalScroll(rememberScrollState())){FamilyContactScreen({contact->action{withContext(Dispatchers.IO){family.get().save(contact)};contactStatus(true)}},{remove()},enabled=!busy)}
 Route.PRIVACY->Column(Modifier.verticalScroll(rememberScrollState())){PrivacyActions(onRemoveContact={remove()},enabled=!busy);AccessibleButton("Consultar quantidade de registros",{action{val count=withContext(Dispatchers.IO){eventPrivacy.get().count()};"Registros neste aparelho: $count."}},!busy);EventEraseConfirmation(onErase={action{val count=withContext(Dispatchers.IO){eventPrivacy.get().eraseConfirmed(true)};"Registros locais excluídos: $count."}},enabled=!busy);if(!busy)LocalHistoryScreen{eventPrivacy.get()}}
 else->Column(Modifier.verticalScroll(rememberScrollState())){
 AccessibleHeading("AXE Guardião")
 AccessibleButton("Ligar para família",{action{val contact=withContext(Dispatchers.IO){family.get().read()};if(contact==null)"Cadastre um contato autorizado." else if(dialFamily(this@MainActivity,contact.e164))"Discador aberto. Confirme a ligação." else "Discador indisponível. Use o telefone para pedir ajuda."}},!busy)
 HelpGuidance()
 AccessibleButton("Registrar pedido de ajuda local",{record(EventKind.HELP)},!busy)
 AccessibleButton("Registrar que estou bem",{record(EventKind.WELLBEING)},!busy)
 AccessibleButton("Analisar mensagem",{payload="";navigate(Route.ANALYSIS)})
 AccessibleButton("Ler QR Code",{payload="";navigate(Route.CAMERA)})
 AccessibleButton("Contato familiar",{navigate(Route.FAMILY_SETUP)})
 AccessibleButton("Privacidade",{navigate(Route.PRIVACY)})
 ProtectionAvailability()
 }
 }
 }}})
 }
 }}
 }
}