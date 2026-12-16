package com.axe.guardiao.ui
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
@Composable fun PrivacyActions(onRemoveContact:()->Unit){Column{ConsentNotice();AccessibleButton("Revogar autorização e remover contato",onRemoveContact);Text("A exclusão de outros registros ainda não está disponível nesta versão.")}}