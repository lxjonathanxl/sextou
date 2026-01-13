package com.lxjonathanxl.android.sextou

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.Date
import java.util.UUID

private const val TAG = "PartyListViewModel"

class PartyListViewModel: ViewModel() {

    private val partyRepository = PartyRepository.get()

    private val _parties: MutableStateFlow<List<Party>> = MutableStateFlow(emptyList())
    val parties
        get() = _parties.asStateFlow()

    init {
        viewModelScope.launch {
            partyRepository.getParties().collect {
                _parties.value = it
            }
        }
    }
}