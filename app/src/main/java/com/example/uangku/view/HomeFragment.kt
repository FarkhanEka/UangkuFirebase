package com.example.uangku.view

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.example.uangku.databinding.FragmentHomeBinding
import com.example.uangku.viewmodel.UangkuViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private val viewModel: UangkuViewModel by viewModels()

    private var id: String? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)


        // Tombol simpan
        binding.btnSimpan.setOnClickListener {
            val desc = binding.desc.text.toString()
            val nominal = binding.nominal.text.toString().toIntOrNull()

            if (desc.isEmpty() || nominal == null) {
                Toast.makeText(requireContext(), "Deskripsi atau nominal tidak valid", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

                // Mode Tambah
                viewModel.addTransaction(desc, nominal)
                Toast.makeText(requireContext(), "Data berhasil ditambahkan", Toast.LENGTH_SHORT).show()

            // Kembali ke halaman sebelumnya
            requireActivity().supportFragmentManager.popBackStack()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}


