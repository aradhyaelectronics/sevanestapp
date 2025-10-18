package `in`.sevanest.sevanestapp.ui.wallet.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import `in`.sevanest.sevanestapp.data.repository.WalletRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class WalletUIState {
    object Loading : WalletUIState()
    data class Success(val balance: Double) : WalletUIState()
    data class Error(val message: String) : WalletUIState()
}

class WalletViewModel(private val walletRepository: WalletRepository) : ViewModel() {

    private val _walletState = MutableStateFlow<WalletUIState>(WalletUIState.Loading)
    val walletState: StateFlow<WalletUIState> = _walletState

    init {
        fetchWalletBalance()
    }

    private fun fetchWalletBalance() {
        viewModelScope.launch {
            try {
                val response = walletRepository.getWalletBalance()
                _walletState.value = WalletUIState.Success(response.balance)
            } catch (e: Exception) {
                _walletState.value = WalletUIState.Error(e.message ?: "An error occurred")
            }
        }
    }

    fun rechargeWallet(amount: Double) {
        viewModelScope.launch {
            try {
                walletRepository.rechargeWallet(amount)
                // TODO: Handle successful recharge
            } catch (e: Exception) {
                // TODO: Handle error
            }
        }
    }
}