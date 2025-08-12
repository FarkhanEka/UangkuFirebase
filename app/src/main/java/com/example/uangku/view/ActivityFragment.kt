package com.example.uangku.view

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.uangku.R
import com.example.uangku.adapter.DataAdapter
import com.example.uangku.data.model.UangKuItem
import com.example.uangku.databinding.FragmentActivityBinding
import com.example.uangku.viewmodel.UangkuViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class ActivityFragment : Fragment() {

    private var _binding: FragmentActivityBinding? = null
    val binding get() = _binding!!

    private val viewModel: UangkuViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentActivityBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel.loadTransactions()

        viewModel.transactions.observe(viewLifecycleOwner) { list ->
            val adapter = DataAdapter(
                dataList = list,
                onItemClick = { item ->
                    Log.d("ITEM CLICK", "Clicked ID: ${item.id}")

                    val bundle = Bundle().apply {
                        putString("ID", item.id)
                        putString("DESC", item.desc)
                        putInt("NOMINAL", item.nominal)
                    }

                    val fragment = UpdateFragment().apply {
                        arguments = bundle
                    }

                    requireActivity().supportFragmentManager.beginTransaction()
                        .replace(R.id.frameContainer, fragment)
                        .addToBackStack(null)
                        .commit()
                },
                onDeleteClick = { id ->
                    Log.d("DELETE CLICK", "Delete ID: $id")
                    viewModel.deleteTransaction(id)
                }
            )


            binding.rvNote.layoutManager = LinearLayoutManager(requireContext())
            binding.rvNote.adapter = adapter
        }

        // Observe hasil delete
        viewModel.deleteResult.observe(viewLifecycleOwner) { result ->
            result.onSuccess {
                Log.d("DELETE", "Berhasil dihapus")
                viewModel.loadTransactions() // refresh data
            }.onFailure {
                Log.e("DELETE", "Gagal hapus: ${it.message}")
            }
        }
    }


    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
