package com.karunadakala.ui.events

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.karunadakala.R
import com.karunadakala.data.model.EventType
import com.karunadakala.data.model.KalaEvent
import com.karunadakala.data.repository.EventRepository
import com.karunadakala.databinding.FragmentEventsBinding

class EventsFragment : Fragment() {

    private var _binding: FragmentEventsBinding? = null
    private val binding get() = _binding!!

    private lateinit var adapter: EventAdapter
    private var allEvents: List<KalaEvent> = emptyList()
    private var selectedFilter: String = "ALL"

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentEventsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        loadEvents()
        setupFilterChips()
    }

    private fun setupRecyclerView() {
        adapter = EventAdapter(
            onRegisterClick = { event ->
                val action = EventsFragmentDirections
                    .actionEventsToWorkshopSignup(event.id, event.title)
                findNavController().navigate(action)
            }
        )
        binding.rvEvents.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = this@EventsFragment.adapter
            setHasFixedSize(false)
        }
    }

    private fun loadEvents() {
        allEvents = EventRepository.getAllEvents()
        adapter.submitList(allEvents)
        updateEmptyState(allEvents.isEmpty())
    }

    private fun setupFilterChips() {
        val chips = listOf(
            binding.chipEventAll,
            binding.chipEventWorkshop,
            binding.chipEventPerformance,
            binding.chipEventFestival
        )

        chips.forEach { chip ->
            chip.setOnClickListener {
                selectedFilter = chip.tag.toString()
                updateChipSelection(chips, chip)
                filterEvents(selectedFilter)
            }
        }
    }

    private fun updateChipSelection(chips: List<TextView>, selected: TextView) {
        chips.forEach { chip ->
            if (chip == selected) {
                chip.background = ContextCompat.getDrawable(requireContext(), R.drawable.bg_chip_selected)
                chip.setTextColor(ContextCompat.getColor(requireContext(), R.color.text_on_yellow))
            } else {
                chip.background = ContextCompat.getDrawable(requireContext(), R.drawable.bg_chip_unselected)
                chip.setTextColor(ContextCompat.getColor(requireContext(), R.color.text_secondary))
            }
        }
    }

    private fun filterEvents(filter: String) {
        val filtered = when (filter) {
            "WORKSHOP" -> allEvents.filter { it.type == EventType.WORKSHOP }
            "PERFORMANCE" -> allEvents.filter { it.type == EventType.PERFORMANCE }
            "FESTIVAL" -> allEvents.filter { it.type == EventType.FESTIVAL }
            else -> allEvents
        }
        adapter.submitList(filtered)
        updateEmptyState(filtered.isEmpty())
    }

    private fun updateEmptyState(isEmpty: Boolean) {
        binding.llEventsEmpty.visibility = if (isEmpty) View.VISIBLE else View.GONE
        binding.rvEvents.visibility = if (isEmpty) View.GONE else View.VISIBLE
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
