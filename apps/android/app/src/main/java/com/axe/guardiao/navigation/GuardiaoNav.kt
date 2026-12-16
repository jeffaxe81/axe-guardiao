package com.axe.guardiao.navigation
import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.ui.NavDisplay
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
@Composable
fun GuardiaoNav(home: @Composable (() -> Unit) -> Unit, privacy: @Composable (() -> Unit) -> Unit) {
    val stack = remember { mutableStateListOf(Route.HOME) }
    NavDisplay(backStack = stack, onBack = { if (stack.size > 1) stack.removeAt(stack.lastIndex) }, entryProvider = { route ->
        NavEntry(route) {
            when(route) {
                Route.PRIVACY -> privacy { if (stack.size > 1) stack.removeAt(stack.lastIndex) }
                else -> home { if (stack.last() != Route.PRIVACY) stack.add(Route.PRIVACY) }
            }
        }
    })
}
