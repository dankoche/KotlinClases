package com.example.tratandoi

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.security.KeyStore.TrustedCertificateEntry

class FirstAppActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_first_app)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val n1 = findViewById<EditText>(R.id.primerboton)
//        val n2 = findViewById<EditText>(R.id.segundoboton)
        val buttonsuma = findViewById<Button>(R.id.botonsuma)
        val resultadotext = findViewById<TextView>(R.id.resultadoTextView)

        buttonsuma.setOnClickListener {

//            val numero2STR = n2.text.toString()
//
//            try{
//                val numero1 = numero1STR.toInt()
//                val numero2 = numero2STR.toInt()
//                val suma = numero1+numero2
//                resultadotext.text = "El resultado de la suma es: $suma"
//            }catch (e: NumberFormatException){
//                resultadotext.text = "Por favor, ingresa números válidos."
//            }
            val numero1STR = n1.text.toString()
            val numero1 = numero1STR.toInt()
            val fibonaccci = fibbonaci(numero1)
            resultadotext.text = "Secuencia: $fibonaccci"

//            val esparcito = esPar(numero1)
//            if (esparcito){
//                resultadotext.text = "Numero es Par"
//            }else{
//                resultadotext.text = "No es Par"
//            }


        }



    }
    fun esPar(num: Int): Boolean {
        if (num % 2 == 0) {
            return true
        } else {
            return false
        }
    }

    fun fibbonaci(num: Int): List<Int> {
        var c1 = 0
        var c2 = 1
        val contenedor = mutableListOf<Int>()

        for (i in 2..num){
            val nextTerm = c1 + c2
            contenedor.add(nextTerm)
            c1 = c2
            c2 = nextTerm

        }
        return contenedor
    }
}