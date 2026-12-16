package com.axe.guardiao.camera
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.camera.core.*
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import androidx.compose.runtime.*
import androidx.compose.material3.*
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.core.content.ContextCompat
import java.util.concurrent.Executors
@Composable fun QrCameraScreen(onResult:(String)->Unit){
 val context=LocalContext.current;val owner=LocalLifecycleOwner.current
 var allowed by remember{mutableStateOf(cameraAllowed(context))}
 val request=rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()){allowed=it}
 if(!allowed){com.axe.guardiao.ui.AccessibleButton("Autorizar câmera",{request.launch(android.Manifest.permission.CAMERA)});return}
 val preview=remember{PreviewView(context)}
 var error by remember{mutableStateOf(false)}
 val callback by rememberUpdatedState(onResult)
 DisposableEffect(owner,preview){
 val executor=Executors.newSingleThreadExecutor();val main=ContextCompat.getMainExecutor(context)
 val future=ProcessCameraProvider.getInstance(context)
 var active=true;var provider:ProcessCameraProvider?=null
 val usePreview=Preview.Builder().build().also{it.setSurfaceProvider(preview.surfaceProvider)}
 val analysis=ImageAnalysis.Builder().setBackpressureStrategy(ImageAnalysis.STRATEGY_KEEP_ONLY_LATEST).build()
 analysis.setAnalyzer(executor,QrFrameAnalyzer{value->main.execute{if(active)callback(value)}})
 future.addListener({if(active){try{provider=future.get();provider?.bindToLifecycle(owner,CameraSelector.DEFAULT_BACK_CAMERA,usePreview,analysis)}catch(_:Exception){error=true}}},main)
 onDispose{active=false;try{analysis.clearAnalyzer();provider?.unbind(usePreview,analysis)}finally{executor.shutdown()}}
 }
 if(error)com.axe.guardiao.ui.StatusText("Câmera indisponível") else AndroidView(factory={preview},modifier=Modifier.fillMaxSize())
}