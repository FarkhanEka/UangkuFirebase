package com.example.uangku.view

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import com.example.uangku.R
import com.example.uangku.data.model.UangKu
import com.example.uangku.data.model.UangKuItem
import com.example.uangku.databinding.FragmentHomeBinding
import com.example.uangku.databinding.FragmentUpdateBinding
import com.example.uangku.viewmodel.UangkuViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class UpdateFragment : Fragment() {

    private var _binding : FragmentUpdateBinding ?= null
    private val binding get() = _binding!!

    private val viewModel: UangkuViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentUpdateBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val id = arguments?.getString("ID").toString()
        val desc = arguments?.getString("DESC")
        val nominal = arguments?.getInt("NOMINAL")

        Log.d("xxx", "id: $id")
        Log.d("xxx", "desc: $desc")
        Log.d("xxx", "nominal: $nominal")

        binding.desc.setText(desc)
        binding.nominal.setText(nominal.toString())

        binding.btnSimpan.setOnClickListener {
            val updateDesc = binding.desc.text.toString()
            val nominalUpdate = binding.nominal.text.toString().toIntOrNull()

            if (nominalUpdate == null) {
                Toast.makeText(requireContext(), "Nominal tidak valid", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val uangku = UangKu(
                desc = updateDesc,
                nominal = nominalUpdate
            )

            lifecycleScope.launch {
                val success = viewModel.updateTransaction(id, uangku)
                if (success) {
                    requireActivity().supportFragmentManager.popBackStack()
                } else {
                    Toast.makeText(requireContext(), "Update gagal", Toast.LENGTH_SHORT).show()
                }
            }

        }
    }


    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}