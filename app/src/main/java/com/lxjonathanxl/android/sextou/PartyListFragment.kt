package com.lxjonathanxl.android.sextou

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.lxjonathanxl.android.sextou.databinding.FragmentPartyListBinding
import kotlinx.coroutines.launch

private const val TAG = "PartyListFragment"

class PartyListFragment: Fragment() {

    //Fragments stays in the stack when not visible so its smart to free its view
    private var _binding: FragmentPartyListBinding? = null
    private val binding
            get() = checkNotNull(_binding) {
                "Cannot access binding because it is null. Is the view visible?"
            }

    private val partyListViewModel: PartyListViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentPartyListBinding.inflate(inflater, container, false)

        binding.partyRecyclerView.layoutManager = LinearLayoutManager(context)

        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                partyListViewModel.parties.collect { parties ->
                    binding.partyRecyclerView.adapter =
                        PartyListAdapter(parties) { partyId ->
                            findNavController().navigate(
                                PartyListFragmentDirections.showPartyDetail(partyId)
                            )
                        }
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

}