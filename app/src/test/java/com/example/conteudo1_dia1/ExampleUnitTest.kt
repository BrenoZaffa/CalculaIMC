package com.example.conteudo1_dia1

import com.example.conteudo1_dia1.util.calculaImc
import org.junit.Test

import org.junit.Assert.*
import java.util.Locale

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */
class ExampleUnitTest {
    @Test
    fun addition_isCorrect() {
        assertTrue("O IMC está correto?", calculaImc(90.0, 1.90, Locale.getDefault().language) in 24.0..25.0)
    }
}