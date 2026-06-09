package com.blas.creditappdemo.ui.form.view

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.blas.creditappdemo.databinding.FragmentVerifikasiDokumenBinding
import com.blas.creditappdemo.R


class VerifikasiDokumen : Fragment() {

    private var _binding: FragmentVerifikasiDokumenBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentVerifikasiDokumenBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnBackFormulir.setOnClickListener {
            findNavController().popBackStack()
        }

        binding.btnScoring.setOnClickListener {
            findNavController().navigate(R.id.action_verifikasi_to_hasil_scoring)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}