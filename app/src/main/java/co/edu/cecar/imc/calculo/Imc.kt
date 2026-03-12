package co.edu.cecar.imc.calculo



    fun calcularIMC(peso: Double, estatura: Double): Double{

        return peso/(estatura*estatura)

    }

    fun calcularCategoriaIMC(imc: Double): String {


        if (imc < 18) {
            return "Bajo"
        }

        return  "Obesidad"
    }
