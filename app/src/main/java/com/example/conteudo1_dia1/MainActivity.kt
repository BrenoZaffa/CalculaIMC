package com.example.conteudo1_dia1

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.text.DecimalFormat
import kotlin.math.pow

class MainActivity : AppCompatActivity() {

    private lateinit var etPeso : EditText
    private lateinit var etAltura : EditText
    private lateinit var btnCalcular : Button
    private lateinit var btnLimpar : Button
    private lateinit var tvIMC : TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        init()
    }

    private fun init(){
        etPeso = findViewById(R.id.etPeso)
        etAltura = findViewById(R.id.etAltura)
        btnCalcular = findViewById(R.id.btnCalcular)
        btnLimpar = findViewById(R.id.btnLimpar)
        tvIMC = findViewById(R.id.tvIMC)

        btnCalcular.setOnClickListener {
            btCalcularOnClick()
        }

        btnLimpar.setOnClickListener {
            btLimparOnClick()
        }
    }

    private fun btCalcularOnClick(){
        val peso = etPeso.text.toString().toDoubleOrNull()
        val altura = etAltura.text.toString().toDoubleOrNull()

        if(peso == null){
            etPeso.error = "Peso inválido"
            return
        }

        if(altura == null){
            etAltura.error = "Altura inválida"
            return
        }

        val imc = peso / altura.pow(2)

        tvIMC.text = DecimalFormat("0.00").format(imc)
    }

    private fun btLimparOnClick(){
        etPeso.text.clear()
        etAltura.text.clear()
        etPeso.error = null
        etAltura.error = null
        tvIMC.text = "0.0"
    }
}