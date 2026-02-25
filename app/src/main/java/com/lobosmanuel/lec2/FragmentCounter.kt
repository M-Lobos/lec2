package com.lobosmanuel.lec2

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.lobosmanuel.lec2.databinding.FragmentCounterBinding

class FragmentCounter : Fragment() {
    private var _binding: FragmentCounterBinding? = null
    private val binding get() = _binding!!

    private var valor : Int =0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // 🔹 Restaurar valor antes de que se cree la vista

        if(savedInstanceState != null){

            valor = savedInstanceState.getInt("contador",0)
        }

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ):  View {
        _binding = FragmentCounterBinding.inflate(inflater, container, false)
        return binding.root
    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        // 🔹 Mostrar el valor en la vista
        binding.textViewFragmentCounter.text = valor.toString()
    }

    // 🔹 Función pública para actualizar el contador desde la Activity
    fun actualizarContador(nuevoValor :Int){
        this.valor = nuevoValor
        // 🔹 Solo actualizamos si binding no es null
        if(_binding != null)
            binding.textViewFragmentCounter.text = nuevoValor.toString()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt("contador", valor)
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }

}