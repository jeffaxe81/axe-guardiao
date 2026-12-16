package com.axe.guardiao.ai
data class ModelManifest(val version:Long,val sha256:String,val size:Long,val inputName:String,val outputName:String) {
 fun valid()=version>0 && sha256.matches(Regex("[a-f0-9]{64}")) && size in 1..31457280 && inputName.isNotBlank() && outputName.isNotBlank() && inputName.length in 1..128 && outputName.length in 1..128 && inputName.none{it.isISOControl()} && outputName.none{it.isISOControl()}
}