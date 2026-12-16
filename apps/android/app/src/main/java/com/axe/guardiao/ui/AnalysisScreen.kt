package com.axe.guardiao.ui
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.axe.guardiao.domain.*
import com.axe.guardiao.message.LocalMessageAnalyzer
import kotlinx.coroutines.launch
@Composable fun AnalysisScreen(initialText:String="") {
 var text by remember { mutableStateOf(initialText) }; var result by remember { mutableStateOf("Nenhuma análise realizada") }
 val scope=rememberCoroutineScope()
 Column(Modifier.verticalScroll(rememberScrollState()).padding(16.dp)){
 Text("Analisar mensagem ou link")
 AnalysisNotice()
 if(text.isNotBlank()) QrResult(text)
 OutlinedTextField(value=text,onValueChange={if(it.length<=16384){text=it;result="Análise pendente"}},label={Text("Cole voluntariamente o conteúdo")})
 Button(onClick={val input=text;scope.launch{val a=LocalMessageAnalyzer().analyze(SharedInput.Text(input));if(text==input)result=when(a.risk){Risk.HIGH->"Sinais fortes de golpe. Não pague nem compartilhe códigos.";Risk.MODERATE->"Atenção: confirme por canal oficial.";else->"Risco desconhecido. Não é garantia de segurança."}}},enabled=text.isNotBlank(),modifier=Modifier.heightIn(min=72.dp)){Text("Analisar")}
 StatusText(result)
 Button(onClick={text="";result="Conteúdo removido"}){Text("Limpar")}
 }
}