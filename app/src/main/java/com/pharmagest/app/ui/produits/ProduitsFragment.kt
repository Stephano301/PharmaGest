package com.pharmagest.app.ui.produits

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.pharmagest.app.databinding.FragmentProduitsBinding

class ProduitsFragment : Fragment() {
    private lateinit var binding: FragmentProduitsBinding
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        binding = FragmentProduitsBinding.inflate(inflater, container, false)
        return binding.root
    }
}