package com.pharmagest.app.ui.ventes

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.pharmagest.app.databinding.FragmentVentesBinding

class VentesFragment : Fragment() {
    private lateinit var binding: FragmentVentesBinding
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        binding = FragmentVentesBinding.inflate(inflater, container, false)
        return binding.root
    }
}