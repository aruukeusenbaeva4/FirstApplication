package com.example.firstapplication.ui.fragments
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import coil3.load
import com.example.firstapplication.databinding.FragmentProductDetailBinding
import com.example.firstapplication.ui.adapters.ProductAdapter
import com.example.firstapplication.ui.fragments.cart.CartViewModel
import com.example.firstapplication.ui.models.UiState
import com.example.firstapplication.ui.fragments.product.ProductDetailViewModel
import kotlinx.coroutines.launch
import org.koin.androidx.viewmodel.ext.android.viewModel


class ProductDetailFragment : Fragment() {
    private var _binding: FragmentProductDetailBinding? = null
    private val binding get() = _binding!!
    private val args: ProductDetailFragmentArgs by navArgs()
    private val viewModel: ProductDetailViewModel by viewModel()
    private val cartViewModel: CartViewModel by viewModel()


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentProductDetailBinding.inflate(inflater, container, false)
        return  binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel.loadProductById(args.productId)




        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.state.collect { state ->
                when(state){
                    is UiState.Loading -> {
                        binding.progressBarDetail.isVisible = true
                    }
                    is UiState.Success ->{
                        val product = state.data
                        val rate = product.rating?.rate ?:0.0
                        val count = product.rating?.count ?: 0
                        binding.tvTitle.text = product.title
                        binding.tvDesc.text = product.description
                        binding.tvRate.text = String.format("%.1f", rate)
                        binding.tvCount.text = "$count ratings"
                        binding.tvPrice.text = "${product.price}"
                        binding.ivProduct.load(product.image)
                        binding.tvCategory.text = product.category
                        binding.ratingBar.rating = rate.toFloat()
                        binding.progressBarDetail.isVisible = false
                        binding.btnBuy.setOnClickListener {
                            cartViewModel.addToCart(product)
                            Toast.makeText(requireContext(), "Added!", Toast.LENGTH_SHORT).show()
                        }
                    }
                    is UiState.Error -> {
                        binding.progressBarDetail.isVisible = false
                        binding.cvProduct.isVisible = false
                        Toast.makeText(requireContext(), state.message, Toast.LENGTH_SHORT).show()


                    }
                }

            }
        }
    }
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}