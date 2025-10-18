package `in`.sevanest.sevanestapp.ui.partner.viewmodel

import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import `in`.sevanest.sevanestapp.data.remote.model.PartnerStatsResponse
import `in`.sevanest.sevanestapp.data.remote.model.ServicePartner
import `in`.sevanest.sevanestapp.data.repository.PartnerRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class PartnerProfileUIState {
    object Loading : PartnerProfileUIState()
    data class Success(val partner: ServicePartner) : PartnerProfileUIState()
    data class Error(val message: String) : PartnerProfileUIState()
}

sealed class PartnerStatsUIState {
    object Loading : PartnerStatsUIState()
    data class Success(val stats: PartnerStatsResponse) : PartnerStatsUIState()
    data class Error(val message: String) : PartnerStatsUIState()
}

sealed class KycUploadUIState {
    object Idle : KycUploadUIState()
    object Loading : KycUploadUIState()
    data class Success(val partner: ServicePartner) : KycUploadUIState()
    data class Error(val message: String) : KycUploadUIState()
}

class PartnerViewModel(private val partnerRepository: PartnerRepository) : ViewModel() {

    private val _partnerProfileState = MutableStateFlow<PartnerProfileUIState>(PartnerProfileUIState.Loading)
    val partnerProfileState: StateFlow<PartnerProfileUIState> = _partnerProfileState

    private val _partnerStatsState = MutableStateFlow<PartnerStatsUIState>(PartnerStatsUIState.Loading)
    val partnerStatsState: StateFlow<PartnerStatsUIState> = _partnerStatsState

    private val _kycUploadState = MutableStateFlow<KycUploadUIState>(KycUploadUIState.Idle)
    val kycUploadState: StateFlow<KycUploadUIState> = _kycUploadState

    init {
        fetchPartnerProfile()
        fetchPartnerStats()
    }

    fun fetchPartnerProfile() { /* ... */ }
    fun uploadKyc(documentType: String, imageUri: Uri) { /* ... */ }
    fun updateFcmToken(token: String) { /* ... */ }

    private fun fetchPartnerStats() {
        viewModelScope.launch {
            try {
                val stats = partnerRepository.getPartnerStats()
                _partnerStatsState.value = PartnerStatsUIState.Success(stats)
            } catch (e: Exception) {
                _partnerStatsState.value = PartnerStatsUIState.Error(e.message ?: "An error occurred")
            }
        }
    }
}