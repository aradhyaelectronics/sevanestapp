package `in`.sevanest.sevanestapp.ui.referral.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import `in`.sevanest.sevanestapp.data.repository.ReferralRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class ReferralUIState {
    object Loading : ReferralUIState()
    data class Success(val referralCode: String) : ReferralUIState()
    data class Error(val message: String) : ReferralUIState()
}

class ReferralViewModel(private val referralRepository: ReferralRepository) : ViewModel() {

    private val _referralState = MutableStateFlow<ReferralUIState>(ReferralUIState.Loading)
    val referralState: StateFlow<ReferralUIState> = _referralState

    init {
        fetchReferralCode()
    }

    private fun fetchReferralCode() {
        viewModelScope.launch {
            try {
                val response = referralRepository.getReferralCode()
                _referralState.value = ReferralUIState.Success(response.referralCode)
            } catch (e: Exception) {
                _referralState.value = ReferralUIState.Error(e.message ?: "An error occurred")
            }
        }
    }
}