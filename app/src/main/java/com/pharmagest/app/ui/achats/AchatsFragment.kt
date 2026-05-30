package com.pharmagest.app.ui.achats

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.pharmagest.app.databinding.FragmentAchatsBinding

class AchatsFragment : Fragment() {
    private lateinit var binding: FragmentAchatsBinding
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        binding = FragmentAchatsBinding.inflate(inflater, container, false)
        return binding.root
    }
}