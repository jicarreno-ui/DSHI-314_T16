package com.istg.holaistg

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController

/**
 * Ejemplo de navegación desde un producto seleccionado.
 * Adapta el listener al componente/lista que usa tu ProductosFragment.
 */
class ProductosFragmentNavegacionEjemplo : Fragment(R.layout.fragment_productos) {
    fun abrirDetalle(nombreProducto: String) {
        val args = Bundle().apply {
            putString("producto", nombreProducto)
        }
        findNavController().navigate(
            R.id.action_productos_to_detalle,
            args
        )
    }
}