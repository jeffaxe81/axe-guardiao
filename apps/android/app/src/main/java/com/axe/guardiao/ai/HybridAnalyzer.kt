package com.axe.guardiao.ai
import com.axe.guardiao.domain.*
import kotlinx.coroutines.CancellationException
class HybridAnalyzer(private val rules:MessageAnalyzer,private val model:ModelInference):MessageAnalyzer {
 override suspend fun analyze(input:SharedInput):Assessment {
 val base=rules.analyze(input)
 val text=when(input){is SharedInput.Text->input.value;is SharedInput.Qr->input.payload}
 if(!validateSharedInput(text))return Assessment(Risk.UNKNOWN)
 val result=try{model.classify(text)}catch(e:CancellationException){throw e}catch(_:Exception){Assessment(Risk.UNKNOWN)}
 return fuseAdvisory(base,result)
 }
}