package com.axe.guardiao.ui
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
@Composable fun ShareReview(onAccept:()->Unit,onReject:()->Unit){Column{AccessibleHeading("Conteúdo compartilhado");Text("Você recebeu conteúdo compartilhado. Deseja analisá-lo localmente?");AccessibleButton("Analisar",onAccept);AccessibleButton("Descartar",onReject)}}