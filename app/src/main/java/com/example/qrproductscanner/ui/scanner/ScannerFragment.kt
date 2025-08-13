package com.example.qrproductscanner.ui.scanner

import android.Manifest
import android.app.AlertDialog
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.qrproductscanner.R
import com.example.qrproductscanner.data.local.AppDatabase
import com.example.qrproductscanner.data.remote.ApiClient
import com.example.qrproductscanner.data.repository.ScanRepository
import com.example.qrproductscanner.databinding.FragmentScannerBinding
import com.example.qrproductscanner.utils.LocationHelper
import com.journeyapps.barcodescanner.ScanContract
import com.journeyapps.barcodescanner.ScanIntentResult
import com.journeyapps.barcodescanner.ScanOptions
import pub.devrel.easypermissions.AfterPermissionGranted
import pub.devrel.easypermissions.EasyPermissions

class ScannerFragment : Fragment(), EasyPermissions.PermissionCallbacks {

    private var _binding: FragmentScannerBinding? = null
    private val binding get() = _binding!!
    
    private lateinit var locationHelper: LocationHelper
    private val viewModel: ScannerViewModel by viewModels {
        val database = AppDatabase.getInstance(requireContext())
        val repository = ScanRepository(ApiClient.apiService, database.scanHistoryDao())
        ScannerViewModelFactory(repository, locationHelper)
    }
    
    private val barcodeLauncher = registerForActivityResult(ScanContract()) { result: ScanIntentResult ->
        if (result.contents == null) {
            Toast.makeText(requireContext(), "Scan cancelled", Toast.LENGTH_SHORT).show()
        } else {
            handleScanResult(result.contents)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentScannerBinding.inflate(inflater, container, false)
        locationHelper = LocationHelper(requireContext())
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupClickListeners()
        observeViewModel()
    }
    
    private fun setupClickListeners() {
        binding.btnScanQr.setOnClickListener {
            requestPermissionsAndScan()
        }
        
        binding.btnManualEntry.setOnClickListener {
            showManualEntryDialog()
        }
    }
    
    private fun observeViewModel() {
        viewModel.scanResult.observe(viewLifecycleOwner) { result ->
            result?.let {
                if (it.isSuccess) {
                    // Navigate to product details - simplified without Safe Args
                    val bundle = Bundle().apply {
                        putParcelable("productData", it.data)
                    }
                    findNavController().navigate(R.id.productDetailsFragment, bundle)
                } else {
                    Toast.makeText(requireContext(), it.message, Toast.LENGTH_LONG).show()
                }
                viewModel.clearScanResult()
            }
        }
        
        viewModel.isLoading.observe(viewLifecycleOwner) { isLoading ->
            binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
            binding.btnScanQr.isEnabled = !isLoading
            binding.btnManualEntry.isEnabled = !isLoading
        }
    }
    
    @AfterPermissionGranted(LocationHelper.LOCATION_PERMISSION_REQUEST_CODE)
    private fun requestPermissionsAndScan() {
        if (locationHelper.hasLocationPermission()) {
            startQRScanning()
        } else {
            EasyPermissions.requestPermissions(
                this,
                "This app needs location permission to verify QR codes",
                LocationHelper.LOCATION_PERMISSION_REQUEST_CODE,
                *LocationHelper.LOCATION_PERMISSIONS
            )
        }
    }
    
    private fun startQRScanning() {
        val options = ScanOptions().apply {
            setDesiredBarcodeFormats(ScanOptions.QR_CODE)
            setPrompt("Scan a QR code")
            setCameraId(0)
            setBeepEnabled(true)
            setBarcodeImageEnabled(true)
            setOrientationLocked(false)
        }
        barcodeLauncher.launch(options)
    }
    
    private fun handleScanResult(qrCode: String) {
        showPhoneNumberDialog(qrCode)
    }
    
    private fun showPhoneNumberDialog(qrCode: String) {
        val editText = EditText(requireContext()).apply {
            hint = "Enter phone number"
            inputType = android.text.InputType.TYPE_CLASS_PHONE
        }
        
        AlertDialog.Builder(requireContext())
            .setTitle("Phone Number Required")
            .setMessage("Please enter your phone number to verify the QR code")
            .setView(editText)
            .setPositiveButton("Verify") { _, _ ->
                val phoneNumber = editText.text.toString().trim()
                if (phoneNumber.isNotEmpty()) {
                    viewModel.verifyQRCode(phoneNumber, qrCode)
                } else {
                    Toast.makeText(requireContext(), "Phone number is required", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }
    
    private fun showManualEntryDialog() {
        val view = layoutInflater.inflate(R.layout.dialog_manual_entry, null)
        val qrEditText = view.findViewById<EditText>(R.id.etQrCode)
        val phoneEditText = view.findViewById<EditText>(R.id.etPhoneNumber)
        
        AlertDialog.Builder(requireContext())
            .setTitle("Manual Entry")
            .setView(view)
            .setPositiveButton("Verify") { _, _ ->
                val qrCode = qrEditText.text.toString().trim()
                val phoneNumber = phoneEditText.text.toString().trim()
                
                if (qrCode.isNotEmpty() && phoneNumber.isNotEmpty()) {
                    viewModel.verifyQRCode(phoneNumber, qrCode)
                } else {
                    Toast.makeText(requireContext(), "Both fields are required", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        EasyPermissions.onRequestPermissionsResult(requestCode, permissions, grantResults, this)
    }

    override fun onPermissionsGranted(requestCode: Int, perms: MutableList<String>) {
        if (requestCode == LocationHelper.LOCATION_PERMISSION_REQUEST_CODE) {
            startQRScanning()
        }
    }

    override fun onPermissionsDenied(requestCode: Int, perms: MutableList<String>) {
        if (EasyPermissions.somePermissionPermanentlyDenied(this, perms)) {
            AlertDialog.Builder(requireContext())
                .setTitle("Permissions Required")
                .setMessage("Location permission is required to verify QR codes. Please grant it in app settings.")
                .setPositiveButton("Settings") { _, _ ->
                    val intent = Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
                        data = Uri.fromParts("package", requireContext().packageName, null)
                    }
                    startActivity(intent)
                }
                .setNegativeButton("Cancel", null)
                .show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
