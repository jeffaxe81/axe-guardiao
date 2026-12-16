package com.axe.guardiao.ui
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
@Composable fun AccessibleButton(label:String,onClick:()->Unit,enabled:Boolean=true){Button(onClick=onClick,enabled=enabled,modifier=Modifier.fillMaxWidth().padding(vertical=4.dp).heightIn(min=72.dp)){Text(label,modifier=Modifier.padding(vertical=8.dp),fontSize=28.sp,textAlign=androidx.compose.ui.text.style.TextAlign.Center)}}