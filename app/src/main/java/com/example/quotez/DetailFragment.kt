package com.example.quotez

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.quotez.databinding.FragmentDetailBinding

class DetailFragment : Fragment() {

    private lateinit var binding: FragmentDetailBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentDetailBinding.inflate(inflater, container, false)

        val quotes = arguments?.getString("quotes")
        val name = arguments?.getString("name")
        val category = arguments?.getString("category")

        binding.tvQuotes.text = quotes
        binding.tvName.text = name
        binding.tvCategory.text = category

        binding.backButton.setOnClickListener {
            requireActivity().supportFragmentManager.popBackStack()
        }


        return binding.root
    }

}