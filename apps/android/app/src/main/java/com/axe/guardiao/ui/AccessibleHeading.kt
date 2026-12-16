package com.axe.guardiao.ui
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.sp
@Composable fun AccessibleHeading(label:String){Text(label,modifier=Modifier.semantics{heading()},fontSize=28.sp)}