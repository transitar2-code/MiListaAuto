package com.example.milistaauto

import androidx.car.app.CarContext
import androidx.car.app.CarToast
import androidx.car.app.Screen
import androidx.car.app.model.Action
import androidx.car.app.model.ItemList
import androidx.car.app.model.ListTemplate
import androidx.car.app.model.Row
import androidx.car.app.model.Template

class ListaScreen(carContext: CarContext) : Screen(carContext) {

    private val datos = listOf(
        "Plaza San Martín",
        "Cañada",
        "Parque Sarmiento",
        "Patio Olmos",
        "Nueva Córdoba"
    )

    override fun onGetTemplate(): Template {
        val lista = ItemList.Builder()

        datos.forEach { nombre ->
            lista.addItem(
                Row.Builder()
                    .setTitle(nombre)
                    .addText("Tocá para ver un mensaje")
                    .setOnClickListener {
                        CarToast.makeText(carContext, "Elegiste: $nombre", CarToast.LENGTH_SHORT).show()
                    }
                    .build()
            )
        }

        return ListTemplate.Builder()
            .setSingleList(lista.build())
            .setTitle("Mi primera lista")
            .setHeaderAction(Action.APP_ICON)
            .build()
    }
}
