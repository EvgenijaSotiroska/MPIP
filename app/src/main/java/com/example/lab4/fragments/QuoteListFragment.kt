package com.example.lab4.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.lab4.R
import com.example.lab4.api.RetrofitInstance
import com.example.lab4.data.Quote
import com.example.lab4.data.QuotesResponse
import com.example.lab4.databinding.FragmentQuoteListBinding
import com.example.lab4.databinding.ItemQuoteBinding
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class QuoteListFragment : Fragment() {

    private var _binding: FragmentQuoteListBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentQuoteListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())

        RetrofitInstance.api.getQuotes().enqueue(object : Callback<QuotesResponse> {
            override fun onResponse(
                call: Call<QuotesResponse>,
                response: Response<QuotesResponse>
            ) {
                val quotes = response.body()?.quotes ?: emptyList()

                binding.recyclerView.adapter =
                    QuoteAdapter(quotes) { selectedQuote ->
                        openDetailsFragment(selectedQuote)
                    }
            }

            override fun onFailure(call: Call<QuotesResponse>, t: Throwable) {
                // Handle the error (for example, show a Toast)
            }
        })
    }

    private fun openDetailsFragment(quote: Quote) {
        val fragment = QuoteDetailsFragment.newInstance(quote)

        parentFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .addToBackStack(null)
            .commit()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}


class QuoteAdapter(
    private val quotes: List<Quote>,
    private val onItemClick: (Quote) -> Unit
) : RecyclerView.Adapter<QuoteAdapter.QuoteViewHolder>() {

    class QuoteViewHolder(private val binding: ItemQuoteBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(quote: Quote, onItemClick: (Quote) -> Unit) {
            binding.tvId.text = "ID: ${quote.id}"
            binding.tvQuote.text = quote.quote
            binding.tvAuthor.text = quote.author

            binding.root.setOnClickListener {
                onItemClick(quote)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): QuoteViewHolder {
        val binding = ItemQuoteBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return QuoteViewHolder(binding)
    }

    override fun onBindViewHolder(holder: QuoteViewHolder, position: Int) {
        holder.bind(quotes[position], onItemClick)
    }

    override fun getItemCount() = quotes.size
}

