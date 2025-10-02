package com.example.ejercicioslambda

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.ejercicioslambda.databinding.ActivityMainBinding
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    lateinit var mibinding: ActivityMainBinding
    //Creo un array inicial
    var miArray= Array<Int>(10,{
        Log.i("Mensaje","Generando numeros")
        Random.nextInt(1,100) })
    //Creo el arary resulto
    lateinit var miArrayResultado:Array<Int>

    //variable que contiene la funcionn para saber si es primo
    val es_primo:(Int)-> Boolean={num:Int->
        var primo=true
        var divisor=2
        //Recorremos todos los valores entre 2 y num/2


        while (primo && divisor<(num/2)){
            //Comprobamos si el numero es divisible entre el divisor

            primo=(num%divisor!=0)
            //pasamos al siguiente valor de divisor
            divisor++
        }
        //retornamos el valor de la variable
        primo

    }

    //variable que contenga la fucnion para saber si un numnero es magico
    val es_magico:(Int)->Boolean={num:Int->
        var magico=true
        var cubo= Math.pow(num.toDouble(), 3.toDouble())
        var sumdigitos=0
        var digito=0
        var cociente: Int=cubo.toInt()
        //voy separando los digitos del cubo

        while(cociente!=0) {

            //preparo el bucle para la siguiente iteracion
            digito=cociente%10
            cociente=cociente/10
            sumdigitos+=digito
        }
        magico=(sumdigitos==num)

        magico
    }
        //variable que almacena una funcion es capicua
        val es_capicua:(Int)->Boolean={num:Int->
            var capicua = false

            //convierto el numero a String y lo doy la vuelta
            var cadenaReves = num.toString()
            cadenaReves==cadenaReves.reversed()
            capicua=(cadenaReves==num.toString())
            capicua
        }

        //Defino una funcion de orden superior
        fun filtrar_numeros(lista_numero: Array<Int>, func:(Int)-> Boolean): Array<Int>{
            //declaro una lsita vacia que va almacenar
            //los valores de listanumero que cumplen con
            //el fiktro func

            var listaresultado=mutableListOf<Int>()

            //recorro la lista de numeros, es decir el parametro
            //y filtro segun la funcion func los valores que cumplan la condicion definida
            for (elemento in lista_numero){
                //añado a listaresultado si el elemento
                //segun la funcion func es true
                if(func(elemento))
                    listaresultado.add(elemento)
            }
            return listaresultado.toTypedArray()
        }

    override fun onCreate(savedInstanceState: Bundle?) {

        //instancio el objetop binding
        mibinding= ActivityMainBinding.inflate(layoutInflater)

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        //vinculo la vista con el objeto mibinding
        setContentView(mibinding.root)

        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        //llamamos a una funcion que inicizliza los componentes visuales

        inicializarComponenetes()

    }

    private fun inicializarComponenetes() {

        mibinding.etiquetaArrayIni.text=miArray.joinToString(",")
       //asigno funcionalidad al boton
        mibinding.Filtrar.setOnClickListener {

            //averiguar el RadioButton seleccionado
            when(mibinding.radioGroup.checkedRadioButtonId){
                R.id.Primos->{
                    Log.i("Mensaje","Filtro_Primos")
                   this.miArrayResultado=filtrar_numeros(miArray, es_primo)
                }
                R.id.Capicuas->{
                    Log.i("Mensaje","Filtro_Capicuas")
                    this.miArrayResultado=filtrar_numeros(miArray, es_capicua)
                }
                R.id.Magicos->{
                    Log.i("Mensaje","Filtro_Magicos")
                    this.miArrayResultado=filtrar_numeros(miArray, es_magico)
                }
            }
            //mostrar el resultado
            mibinding.etiquetaArrayResultado.text=miArrayResultado.joinToString(",")
        }
    }
}