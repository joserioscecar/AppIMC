package co.edu.cecar.imc

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import co.edu.cecar.imc.calculo.calcularIMC


class MainActivity : AppCompatActivity() {

    private lateinit var etPeso: EditText
    private lateinit var etEstatura: EditText

    private lateinit var btnCalcular: Button
    private lateinit var btnNuevo: Button
    private lateinit var tvCalculoIMC: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        inicializarComponentes()

        btnCalcular.setOnClickListener {
           calcularIMC()
        }

        btnNuevo.setOnClickListener {
            limpiarComponentes()
        }

    }

    private fun calcularIMC() {
        var peso = etPeso.text.toString().toDouble();
        var estatura = etEstatura.text.toString().toDouble();
        var imc = calcularIMC(peso, estatura)
        tvCalculoIMC.text = imc.toString();

    }

    private fun limpiarComponentes() {

        etPeso.text.clear()
        etEstatura.text.clear()
        tvCalculoIMC.setText("0.0")
        etPeso.requestFocus()
    }

    private fun inicializarComponentes() {
        etPeso = findViewById<EditText>(R.id.et_peso)
        etEstatura = findViewById<EditText>(R.id.et_estatura)
        btnCalcular = findViewById<Button>(R.id.btn_calcular)
        btnNuevo = findViewById<Button>(R.id.btn_nuevo)
        tvCalculoIMC = findViewById<TextView>(R.id.tv_calculo_imc)

    }

}