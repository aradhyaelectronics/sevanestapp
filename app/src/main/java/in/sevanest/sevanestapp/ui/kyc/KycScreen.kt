package `in`.sevanest.sevanestapp.ui.kyc

import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import `in`.sevanest.sevanestapp.data.repository.PartnerRepository
import `in`.sevanest.sevanestapp.ui.navigation.Screen
import `in`.sevanest.sevanestapp.ui.partner.viewmodel.KycUploadUIState
import `in`.sevanest.sevanestapp.ui.partner.viewmodel.PartnerViewModel
import `in`.sevanest.sevanestapp.ui.partner.viewmodel.PartnerViewModelFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun KycScreen(navController: NavController, partnerViewModel: PartnerViewModel = viewModel(factory = PartnerViewModelFactory(LocalContext.current))) {
    var documentType by remember { mutableStateOf("Aadhaar Card") }
    var imageUri by remember { mutableStateOf<Uri?>(null) }
    var isDropdownExpanded by remember { mutableStateOf(false) }
    val documentTypes = listOf("Aadhaar Card", "PAN Card", "Voter ID")
    val kycUploadState by partnerViewModel.kycUploadState.collectAsState()
    val context = LocalContext.current

    val imagePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent(),
        onResult = { uri: Uri? -> imageUri = uri }
    )

    Scaffold(
        topBar = { TopAppBar(title = { Text("Submit KYC Document") }) }
    ) { innerPadding ->
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                // Document Type Dropdown
                ExposedDropdownMenuBox(
                    expanded = isDropdownExpanded,
                    onExpandedChange = { isDropdownExpanded = !isDropdownExpanded }
                ) {
                    TextField(
                        value = documentType,
                        onValueChange = {},
                        readOnly = true,
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = isDropdownExpanded) },
                        modifier = Modifier.menuAnchor().fillMaxWidth()
                    )
                    ExposedDropdownMenu(
                        expanded = isDropdownExpanded,
                        onDismissRequest = { isDropdownExpanded = false }
                    ) {
                        documentTypes.forEach { type ->
                            DropdownMenuItem(
                                text = { Text(type) },
                                onClick = {
                                    documentType = type
                                    isDropdownExpanded = false
                                }
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Image Preview
                imageUri?.let {
                    Image(
                        painter = rememberAsyncImagePainter(it),
                        contentDescription = "Selected Document",
                        modifier = Modifier.size(200.dp)
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Upload Button
                Button(onClick = { imagePickerLauncher.launch("image/*") }) {
                    Text(if (imageUri == null) "Select Document Image" else "Change Image")
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Submit Button
                Button(
                    onClick = { imageUri?.let { partnerViewModel.uploadKyc(documentType, it) } },
                    enabled = imageUri != null
                ) {
                    Text("Submit for Verification")
                }
            }

            when (kycUploadState) {
                is KycUploadUIState.Loading -> {
                    CircularProgressIndicator()
                }
                is KycUploadUIState.Success -> {
                    LaunchedEffect(Unit) {
                        Toast.makeText(context, "KYC Document Uploaded!", Toast.LENGTH_SHORT).show()
                        partnerViewModel.fetchPartnerProfile() // Refresh partner profile
                        navController.navigate(Screen.PartnerDashboard.route) {
                            popUpTo(Screen.Kyc.route) { inclusive = true }
                        }
                    }
                }
                is KycUploadUIState.Error -> {
                    val message = (kycUploadState as KycUploadUIState.Error).message
                    LaunchedEffect(message) {
                        Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
                    }
                }
                else -> {}
            }
        }
    }
}