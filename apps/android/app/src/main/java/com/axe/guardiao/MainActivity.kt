package com.axe.guardiao
import android.os.Bundle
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
 override fun onCreate(savedInstanceState:Bundle?){
 super.onCreate(savedInstanceState)
 com.axe.guardiao.security.protectScreen(this)
 val shared=sharedText(intent)
 intent.removeExtra(android.content.Intent.EXTRA_TEXT)
 setContent{MaterialTheme{
 var status by remember{mutableStateOf("Modo local. Nenhum alerta remoto disponível.")}
 var busy by remember{mutableStateOf(false)}
 var page by remember{mutableStateOf(if(shared!=null)"share" else "home")}
 var payload by remember{mutableStateOf(shared.orEmpty())}
 val scope=rememberCoroutineScope()
 fun action(block:suspend ()->String){if(busy)return;busy=true;scope.launch{try{status=block()}catch(e:CancellationException){throw e}catch(_:Exception){status="Operação indisponível. Nenhum alerta enviado."}finally{busy=false}}}
 fun record(kind:EventKind)=action{withContext(Dispatchers.IO){processor.get().enqueue(kind)};localEventStatus(true)}
 fun remove()=action{withContext(Dispatchers.IO){family.get().remove()};contactRemovalNotice()}
 Column{
 StatusText(status)
 if(page!="home")AccessibleButton("Voltar",{page="home";payload=""})
 when(page){
 "share"->ShareReview({page="analysis"},{payload="";page="home"})
 "analysis"->AnalysisScreen(payload)
 "camera"->Box(Modifier.weight(1f)){QrScanPage({page="home"},{payload=it;page="analysis"})}
 "family"->Column(Modifier.verticalScroll(rememberScrollState())){FamilyContactScreen({contact->action{withContext(Dispatchers.IO){family.get().save(contact)};contactStatus(true)}},{remove()})}
 "privacy"->PrivacyActions{remove()}
 else->Column(Modifier.verticalScroll(rememberScrollState())){
 AccessibleHeading("AXE Guardião")
 AccessibleButton("Ligar para família",{action{val contact=withContext(Dispatchers.IO){family.get().read()};if(contact!=null && dialFamily(this@MainActivity,contact.e164))"Discador aberto. Confirme a ligação." else "Cadastre um contato autorizado."}},!busy)
 AccessibleButton("Preciso de ajuda",{record(EventKind.HELP)},!busy)
 AccessibleButton("Estou bem",{record(EventKind.WELLBEING)},!busy)
 AccessibleButton("Analisar mensagem",{payload="";page="analysis"})
 AccessibleButton("Ler QR Code",{page="camera"})
 AccessibleButton("Contato familiar",{page="family"})
 AccessibleButton("Privacidade",{page="privacy"})
 HelpGuidance()
 }
 }
 }
 }}
 }
}