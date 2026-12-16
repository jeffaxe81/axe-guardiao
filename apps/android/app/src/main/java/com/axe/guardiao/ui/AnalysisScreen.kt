package com.axe.guardiao.ui
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.axe.guardiao.domain.*
import com.axe.guardiao.message.LocalMessageAnalyzer
import kotlinx.coroutines.launch
@Composable fun AnalysisScreen(initialText:String="") {
 var text by remember { mutableStateOf(initialText.takeIf(::validateSharedInput).orEmpty()) }; var result by remember { mutableStateOf("Nenhuma análise realizada") }; var qrNotice by remember { mutableStateOf("") }
 val scope=rememberCoroutineScope()
 val analyzer=remember{com.axe.guardiao.ai.HybridAnalyzer(LocalMessageAnalyzer(),com.axe.guardiao.ai.UnavailableInference())}
 var generation by remember{mutableStateOf(0L)}
 var job by remember{mutableStateOf<kotlinx.coroutines.Job?>(null)}
 Column(Modifier.verticalScroll(rememberScrollState()).padding(16.dp)){
 AccessibleHeading("Analisar mensagem ou link")
 AnalysisNotice()
 
 OutlinedTextField(value=text,onValueChange={if(it.length<=16384){job?.cancel();text=it;generation++;qrNotice="";result="Análise pendente"}},label={Text("Cole voluntariamente o conteúdo")},modifier=Modifier.fillMaxWidth())
 Button(onClick={val input=text;val request=++generation;job?.cancel();qrNotice="";result="Analisando conteúdo…";job=scope.launch{try{val a=kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.Default){analyzer.analyze(SharedInput.Text(input))};val guidance=kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.Default){val kind=com.axe.guardiao.message.classifyQr(input);if(kind==com.axe.guardiao.message.QrKind.OTHER)"" else com.axe.guardiao.message.qrGuidance(kind)};if(generation==request){qrNotice=guidance;result=when(a.risk){Risk.HIGH,Risk.CRITICAL->"Sinais fortes de golpe. Não pague nem compartilhe códigos.";Risk.MODERATE->"Atenção: confirme por canal oficial.";else->"Risco desconhecido. Não é garantia de segurança."}}}catch(e:kotlinx.coroutines.CancellationException){throw e}catch(_:Exception){if(generation==request){qrNotice="";result="Análise indisponível. Confirme por canal oficial."}}}},enabled=validateSharedInput(text) && result!="Analisando conteúdo…",modifier=Modifier.fillMaxWidth().heightIn(min=72.dp)){Text("Analisar",fontSize=28.sp)}
 StatusText(result)
 if(qrNotice.isNotEmpty())StatusText(qrNotice)
 AccessibleButton("Limpar conteúdo",{job?.cancel();text="";generation++;qrNotice="";result="Conteúdo removido"})
 }
}