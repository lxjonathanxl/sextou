package com.lxjonathanxl.android.sextou

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.lxjonathanxl.android.sextou.databinding.ListItemPartyBinding
import com.lxjonathanxl.android.sextou.databinding.ListItemPartyTicketBinding
import android.text.format.DateFormat
import java.util.UUID

// Constants to identify the two different layouts
private const val VIEW_TYPE_NORMAL = 0
private const val VIEW_TYPE_TICKET = 1

class PartyHolder (
    private val binding: ListItemPartyBinding
) : RecyclerView.ViewHolder(binding.root) {
    fun bind(party: Party, onPartyClicked: (partyId: UUID) -> Unit) {
        binding.partyTitle.text = party.title
        binding.partyDate.text = DateFormat.format("MMMM d, yyyy", party.date)

        binding.root.setOnClickListener {
            onPartyClicked(party.id)
        }

        binding.partyAttend.visibility = if (party.willAttend) {
            View.VISIBLE
        } else {
            View.GONE
        }
    }
}

// ViewHolder for the ticketed version
class TicketHolder(
    private val binding: ListItemPartyTicketBinding
) : RecyclerView.ViewHolder(binding.root) {
    fun bind(party: Party, onPartyClicked: (partyId: UUID) -> Unit) {
        binding.partyTitle.text = party.title
        binding.partyDate.text = DateFormat.format("MMMM d, yyyy", party.date)

        binding.buyTicketButton.setOnClickListener {

        }

        binding.root.setOnClickListener {
            onPartyClicked(party.id)
        }

        binding.partyAttend.visibility = if (party.willAttend) {
            View.VISIBLE
        } else {
            View.GONE
        }
    }
}

class PartyListAdapter(private val parties: List<Party>,
                       private val onPartyClicked: (partyId: UUID) -> Unit
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    override fun getItemViewType(position: Int): Int {
        // Logic to choose layout based on requiresTicket field
        return if (parties[position].requiresTicket) {
            VIEW_TYPE_TICKET
        } else {
            VIEW_TYPE_NORMAL
        }
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)

        return when (viewType) {
            VIEW_TYPE_TICKET -> {
                val binding = ListItemPartyTicketBinding.inflate(inflater, parent, false)
                TicketHolder(binding)
            }
            else -> {
                val binding = ListItemPartyBinding.inflate(inflater, parent, false)
                PartyHolder(binding)
            }
        }
    }

    override fun onBindViewHolder(
        holder: RecyclerView.ViewHolder,
        position: Int
    ) {
        val party = parties[position]
        when (holder) {
            is TicketHolder -> holder.bind(party, onPartyClicked)
            is PartyHolder -> holder.bind(party, onPartyClicked)
        }
    }

    override fun getItemCount() = parties.size

}