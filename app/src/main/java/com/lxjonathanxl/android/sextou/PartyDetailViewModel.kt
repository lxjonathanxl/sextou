package com.lxjonathanxl.android.sextou

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.UUID

class PartyDetailViewModel(partyId: UUID) : ViewModel() {
    private val partyRepository = PartyRepository.get()

    private val _party: MutableStateFlow<Party?> = MutableStateFlow(null)
    val party: StateFlow<Party?> = _party.asStateFlow()

    init {
        viewModelScope.launch {
            _party.value = partyRepository.getParty(partyId)
        }
    }

    fun updateParty(onUpdate: (Party) -> Party) {
        _party.update { oldParty ->
            oldParty?.let { onUpdate(it) }
        }
    }

    override fun onCleared() {
        super.onCleared()
        party.value?.let { partyRepository.updateParty(it) }
    }
}

class PartyDetailViewModelFactory(
    private val partyId: UUID
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return PartyDetailViewModel(partyId) as T
    }
}
