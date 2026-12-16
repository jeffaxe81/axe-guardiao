package com.axe.guardiao.ui
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.axe.guardiao.camera.*
@Composable fun QrScanPage(onBack:()->Unit,onPayload:(String)->Unit){
 Column{AccessibleButton("Voltar",onBack);StatusText(CAMERA_PRIVACY_NOTICE);Box(Modifier.weight(1f)){QrCameraScreen{if(acceptedQrPayload(it))onPayload(it)else onBack()}}}
}