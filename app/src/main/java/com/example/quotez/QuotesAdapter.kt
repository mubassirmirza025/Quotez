package com.example.quotez

import android.annotation.SuppressLint
import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.RecyclerView
import com.example.quotez.databinding.ItemsQuotesBinding

class QuotesAdapter(
    private val context: Context,
    private var quotesList: ArrayList<QuotesModel>
) :
    RecyclerView.Adapter<QuotesAdapter.QuotesViewHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): QuotesViewHolder {
        val binding = ItemsQuotesBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return QuotesViewHolder(binding)
    }

    override fun onBindViewHolder(holder: QuotesViewHolder, position: Int) {
        holder.bind(quotesList[position])
    }

    override fun getItemCount(): Int {
        return quotesList.size
    }

    inner class QuotesViewHolder(private var binding: ItemsQuotesBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(model: QuotesModel) {
            binding.apply {
                tvQuotes.text = model.quotes
                tvName.text = model.name
            }

            binding.quotesCard.setOnClickListener {
                val bundle = Bundle().apply {
                    putString("quotes", model.quotes)
                    putString("name", model.name)
                    putString("category", model.category)
                }

                val detailFragment = DetailFragment()
                detailFragment.arguments = bundle

                val fragmentManager = (context as AppCompatActivity).supportFragmentManager
                fragmentManager.beginTransaction()
                    .replace(R.id.frame_layout, detailFragment)
                    .addToBackStack(null)
                    .commit()
            }
        }
    }

    @SuppressLint("NotifyDataSetChanged")
    fun updateData(newList: ArrayList<QuotesModel>) {
        quotesList = newList
        notifyDataSetChanged()
    }
}