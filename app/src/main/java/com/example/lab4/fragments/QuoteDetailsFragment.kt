import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.lab4.data.Quote
import com.example.lab4.databinding.FragmentQuoteDetailsBinding

class QuoteDetailsFragment : Fragment() {

    private var _binding: FragmentQuoteDetailsBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentQuoteDetailsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val quote = requireArguments().getParcelable<Quote>("quote")!!

        binding.tvId.text = "ID: ${quote.id}"
        binding.tvQuote.text = quote.quote
        binding.tvAuthor.text = quote.author
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        fun newInstance(quote: Quote): QuoteDetailsFragment {
            val fragment = QuoteDetailsFragment()
            fragment.arguments = Bundle().apply {
                putParcelable("quote", quote)
            }
            return fragment
        }
    }
}
