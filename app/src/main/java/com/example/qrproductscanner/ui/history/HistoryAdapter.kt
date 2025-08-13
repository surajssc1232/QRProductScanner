package com.example.qrproductscanner.ui.history

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.qrproductscanner.R
import com.example.qrproductscanner.data.model.ScanHistoryItem
import com.example.qrproductscanner.databinding.ItemHistoryBinding
import java.text.SimpleDateFormat
import java.util.Locale

class HistoryAdapter : ListAdapter<ScanHistoryItem, HistoryAdapter.HistoryViewHolder>(HistoryDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HistoryViewHolder {
        val binding = ItemHistoryBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return HistoryViewHolder(binding)
    }

    override fun onBindViewHolder(holder: HistoryViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class HistoryViewHolder(private val binding: ItemHistoryBinding) : RecyclerView.ViewHolder(binding.root) {
        
        private val dateFormat = SimpleDateFormat("MMM dd, yyyy HH:mm", Locale.getDefault())
        
        fun bind(item: ScanHistoryItem) {
            binding.apply {
                tvQrCode.text = "QR: ${item.qrCode}"
                tvPhoneNumber.text = "Phone: ${item.phoneNumber}"
                tvProductName.text = item.productName ?: "Unknown Product"
                tvScanDate.text = dateFormat.format(item.scanDate)
                
                // Status indicator
                val status = if (item.isSuccessful) "Success" else "Failed"
                tvStatus.text = status
                tvStatus.setTextColor(
                    if (item.isSuccessful) {
                        itemView.context.getColor(android.R.color.holo_green_dark)
                    } else {
                        itemView.context.getColor(android.R.color.holo_red_dark)
                    }
                )
                
                // Location info
                if (item.latitude != null && item.longitude != null) {
                    tvLocation.text = "Location: ${String.format("%.4f", item.latitude)}, ${String.format("%.4f", item.longitude)}"
                    tvLocation.visibility = View.VISIBLE
                } else {
                    tvLocation.visibility = View.GONE
                }
                
                // Product image
                if (!item.productImage.isNullOrEmpty()) {
                    Glide.with(itemView.context)
                        .load(item.productImage)
                        .placeholder(R.drawable.ic_placeholder)
                        .error(R.drawable.ic_placeholder)
                        .into(ivProductImage)
                } else {
                    ivProductImage.setImageResource(R.drawable.ic_placeholder)
                }
            }
        }
    }
}

class HistoryDiffCallback : DiffUtil.ItemCallback<ScanHistoryItem>() {
    override fun areItemsTheSame(oldItem: ScanHistoryItem, newItem: ScanHistoryItem): Boolean {
        return oldItem.id == newItem.id
    }

    override fun areContentsTheSame(oldItem: ScanHistoryItem, newItem: ScanHistoryItem): Boolean {
        return oldItem == newItem
    }
}
