package com.example.conteudo1_dia1

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.conteudo1_dia1.util.calculaImc
import java.text.DecimalFormat
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private lateinit var etPeso : EditText
    private lateinit var etAltura : EditText
    private lateinit var btCalcular : Button
    private lateinit var btLimpar : Button
    private lateinit var tvResultado : TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        init()
    }

    private fun init(){
        etPeso = findViewById(R.id.etPeso)
        etAltura = findViewById(R.id.etAltura)
        btCalcular = findViewById(R.id.btCalcular)
        btLimpar = findViewById(R.id.btLimpar)
        tvResultado = findViewById(R.id.tvResultado)

        btCalcular.setOnClickListener {
            btCalcularOnClick()
        }

        btLimpar.setOnClickListener {
            btLimparOnClick()
        }
    }

    private fun btCalcularOnClick(){
        val peso = etPeso.text.toString().toDoubleOrNull()
        val altura = etAltura.text.toString().toDoubleOrNull()

        if(peso == null){
            etPeso.error = getString(R.string.peso_invalido)
            return
        }

        if(altura == null){
            etAltura.error = getString(R.string.altura_invalida)
            return
        }

        val locale = Locale.getDefault()

        val imc :Double = calculaImc(peso, altura, locale.language)

        tvResultado.text = DecimalFormat("0.00").format(imc)
    }

    private fun btLimparOnClick(){
        etPeso.text.clear()
        etAltura.text.clear()
        etPeso.error = null
        etAltura.error = null
        tvResultado.text = getString(R.string.zero)
    }
}