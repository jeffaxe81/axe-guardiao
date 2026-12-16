package com.axe.guardiao.ui
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.axe.guardiao.message.*
@Composable fun QrResult(payload:String){Text(qrGuidance(classifyQr(payload)))}