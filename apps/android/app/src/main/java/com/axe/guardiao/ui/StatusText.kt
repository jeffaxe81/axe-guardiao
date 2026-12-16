package com.axe.guardiao.ui
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.sp
@Composable fun StatusText(message: String) { Text(message, modifier = Modifier.semantics { liveRegion = LiveRegionMode.Polite }, fontSize = 24.sp) }
