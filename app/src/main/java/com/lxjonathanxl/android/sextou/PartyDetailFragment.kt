package com.lxjonathanxl.android.sextou

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.core.widget.doOnTextChanged
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.navArgs
import com.lxjonathanxl.android.sextou.databinding.FragmentPartyDetailBinding
import kotlinx.coroutines.launch
import java.util.Date
import java.util.UUID

private const val TAG = "PartyDetailFragment"

class PartyDetailFragment : Fragment() {

    //Fragments stays in the stack when so visible but its smart to free its view
    private var _binding: FragmentPartyDetailBinding? = null
    private val binding
        get() = checkNotNull(_binding) {
            "Cannot access binding because it is null. Is the view visible?"
        }

    private val args: PartyDetailFragmentArgs by navArgs()

    private val partyDetailViewModel: PartyDetailViewModel by viewModels {
        PartyDetailViewModelFactory(args.partyId)
    }


    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentPartyDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.apply {
            partyTitle.doOnTextChanged { text, _, _, _ ->
                partyDetailViewModel.updateParty { oldParty ->
                    oldParty.copy(title = text.toString())
                }
            }

            partyDate.apply {
                isEnabled = false
            }

            partyAttend.setOnCheckedChangeListener { _, isChecked ->
                partyDetailViewModel.updateParty { oldParty ->
                    oldParty.copy(willAttend = isChecked)
                }
            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {
                partyDetailViewModel.party.collect { party ->

                    Log.d(TAG, "Database returned party for ID ${args.partyId}: $party")

                    party?.let { updateUi(it) }
        }   }  }

        requireActivity().onBackPressedDispatcher.addCallback(viewLifecycleOwner, object :
            OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                if (binding.partyTitle.text.isNullOrBlank()) {
                    // Show a hint/error to the user
                    binding.partyTitle.error = "Please provide a title before leaving"
                    Toast.makeText(requireContext(), "Title cannot be blank", Toast.LENGTH_SHORT).show()
                } else {
                    // If title is valid, disable this callback and go back
                    isEnabled = false
                    requireActivity().onBackPressedDispatcher.onBackPressed()
                }
            }
        })
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    private fun updateUi(party: Party) {
        binding.apply {
            if (partyTitle.text.toString() != party.title) {
                partyTitle.setText(party.title)
            }
            partyDate.text = party.date.toString()
            partyAttend.isChecked = party.willAttend
        }
    }
}