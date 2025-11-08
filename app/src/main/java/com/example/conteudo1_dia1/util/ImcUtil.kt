package com.example.conteudo1_dia1.util

import kotlin.math.pow

fun calculaImc(peso: Double, altura: Double, locale: String): Double {
    if (locale.equals("en", ignoreCase = true)) {
        return 703 * peso / altura.pow(2)
    }
    return peso / altura.pow(2)
}