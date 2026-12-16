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
import com.axe.guardiao.navigation.GuardiaoNav
import dagger.hilt.android.AndroidEntryPoint
import dagger.Lazy
import javax.inject.Inject
import kotlinx.coroutines.launch
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
@AndroidEntryPoint
class MainActivity:ComponentActivity(){
 @Inject lateinit var processor:Lazy<EventProcessor>
 override fun onCreate(savedInstanceState:Bundle?){
 super.onCreate(savedInstanceState)
 setContent{MaterialTheme{
 var status by remember{mutableStateOf("Proteção ainda não configurada.")}
 var busy by remember{mutableStateOf(false)}
 var analysis by remember{mutableStateOf(false)}
 val scope=rememberCoroutineScope()
 fun record(kind:EventKind){if(busy)return;busy=true;scope.launch{
 try{withContext(Dispatchers.IO){processor.get().enqueue(kind)};status=localEventStatus(true)}
 catch(e:CancellationException){throw e}catch(_:Exception){status=localEventStatus(false)}finally{busy=false}
 }}
 if(analysis){Column{Button(onClick={analysis=false}){Text("Voltar")};AnalysisScreen()}}
 else GuardiaoNav(home={openPrivacy->Column(Modifier.verticalScroll(rememberScrollState())){
 StatusText(status)
 Button(onClick=openPrivacy){Text("Privacidade")}
 Button(onClick={analysis=true}){Text("Analisar mensagem")}
 HomeScreen(onCallFamily={status="Cadastre um contato autorizado antes de ligar."},onHelp={record(EventKind.HELP)},onWellbeing={record(EventKind.WELLBEING)})
 HelpGuidance()
 }},privacy={back->PrivacyScreen(back)})
 }}
 }
}