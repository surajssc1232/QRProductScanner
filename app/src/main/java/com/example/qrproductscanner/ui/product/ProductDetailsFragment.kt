package com.example.qrproductscanner.ui.product

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.bumptech.glide.Glide
import com.example.qrproductscanner.R
import com.example.qrproductscanner.data.model.ProductData
import com.example.qrproductscanner.databinding.FragmentProductDetailsBinding

class ProductDetailsFragment : Fragment() {

    private var _binding: FragmentProductDetailsBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProductDetailsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupProductDetails()
    }
    
    private fun setupProductDetails() {
        val productData = arguments?.getParcelable<ProductData>("productData")
        
        if (productData == null) {
            binding.tvProductName.text = "Product data not available"
            return
        }
        
        binding.apply {
            tvProductName.text = productData.productName ?: "Unknown Product"
            tvProductDescription.text = productData.productDescription ?: "No description available"
            tvBrand.text = "Brand: ${productData.brand ?: "Unknown"}"
            tvCategory.text = "Category: ${productData.category ?: "Unknown"}"
            tvPrice.text = "Price: ${productData.price ?: "Not available"}"
            tvAvailability.text = "Availability: ${productData.availability ?: "Unknown"}"
            
            val verificationStatus = if (productData.verified == true) "Verified ✓" else "Not Verified ✗"
            tvVerificationStatus.text = verificationStatus
            tvVerificationStatus.setTextColor(
                if (productData.verified == true) {
                    requireContext().getColor(android.R.color.holo_green_dark)
                } else {
                    requireContext().getColor(android.R.color.holo_red_dark)
                }
            )
            
            // Load product image
            if (!productData.productImage.isNullOrEmpty()) {
                Glide.with(this@ProductDetailsFragment)
                    .load(productData.productImage)
                    .placeholder(R.drawable.ic_placeholder)
                    .error(R.drawable.ic_placeholder)
                    .into(ivProductImage)
            } else {
                ivProductImage.setImageResource(R.drawable.ic_placeholder)
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
