package com.axe.guardiao.ui
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
@Composable fun PrivacyActions(onRemoveContact:()->Unit){Column{AccessibleHeading("Privacidade");ConsentNotice();AccessibleButton("Revogar autorização e remover contato",onRemoveContact);StatusText("Você também pode excluir os eventos locais. A exclusão remota não está disponível.")}}