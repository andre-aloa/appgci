package com.corregedoria.processos.security

// Implementação real pode ser ativada facilmente com androidx.biometric
object BiometricAuth {
    fun authenticate(onSuccess: () -> Unit) {
        onSuccess()
    }
}