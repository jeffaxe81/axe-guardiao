package com.axe.guardiao.domain

sealed interface SharedInput {
    data class Text(val value: String): SharedInput
    data class Qr(val payload: String): SharedInput
}
fun validateSharedInput(value: String): Boolean =
    value.isNotBlank() && value.length <= 16384 && value.none { it == '\u0000' }
interface MessageAnalyzer {
    suspend fun analyze(input: SharedInput): Assessment
}
