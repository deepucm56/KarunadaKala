package com.karunadakala.ui.catalog

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.karunadakala.R
import com.karunadakala.data.model.ArtForm
import com.karunadakala.data.model.ArtFormCategory
import com.karunadakala.data.repository.ArtFormRepository
import com.karunadakala.databinding.FragmentCatalogBinding

class CatalogFragment : Fragment() {

    private var _binding: FragmentCatalogBinding? = null
    private val binding get() = _binding!!

    private lateinit var adapter: ArtFormAdapter
    private var allArtForms: List<ArtForm> = emptyList()
    private var selectedCategory: String = "ALL"

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCatalogBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        loadArtForms()
        setupSearch()
        setupCategoryChips()
    }

    private fun setupRecyclerView() {
        adapter = ArtFormAdapter(
            onItemClick = { artForm ->
                val action = CatalogFragmentDirections
                    .actionCatalogToArtFormDetail(artForm.id)
                findNavController().navigate(action)
            },
            onWatchVideo = { artForm ->
                openYouTube(artForm.videoUrl)
            }
        )
        binding.rvArtForms.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = this@CatalogFragment.adapter
            setHasFixedSize(false)
        }
    }

    private fun loadArtForms() {
        allArtForms = ArtFormRepository.getAllArtForms()
        adapter.submitList(allArtForms)
        updateEmptyState(allArtForms.isEmpty())
    }

    private fun setupSearch() {
        binding.etSearch.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                val query = s?.toString() ?: ""
                binding.btnClearSearch.visibility =
                    if (query.isNotEmpty()) View.VISIBLE else View.GONE
                filterArtForms(query, selectedCategory)
            }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })

        binding.btnClearSearch.setOnClickListener {
            binding.etSearch.text?.clear()
        }
    }

    private fun setupCategoryChips() {
        val chips = listOf(
            binding.chipAll,
            binding.chipPerformingArt,
            binding.chipHandicraft,
            binding.chipFolkDance,
            binding.chipTextile,
            binding.chipPainting
        )

        chips.forEach { chip ->
            chip.setOnClickListener {
                selectedCategory = chip.tag.toString()
                updateChipSelection(chips, chip)
                filterArtForms(binding.etSearch.text?.toString() ?: "", selectedCategory)
            }
        }
    }

    private fun updateChipSelection(chips: List<TextView>, selected: TextView) {
        chips.forEach { chip ->
            if (chip == selected) {
                chip.background = ContextCompat.getDrawable(requireContext(), R.drawable.bg_chip_selected)
                chip.setTextColor(ContextCompat.getColor(requireContext(), R.color.text_on_yellow))
                chip.typeface = android.graphics.Typeface.create(
                    androidx.core.content.res.ResourcesCompat.getFont(requireContext(), R.font.poppins_semibold),
                    android.graphics.Typeface.NORMAL
                )
            } else {
                chip.background = ContextCompat.getDrawable(requireContext(), R.drawable.bg_chip_unselected)
                chip.setTextColor(ContextCompat.getColor(requireContext(), R.color.text_secondary))
                chip.typeface = android.graphics.Typeface.create(
                    androidx.core.content.res.ResourcesCompat.getFont(requireContext(), R.font.poppins_regular),
                    android.graphics.Typeface.NORMAL
                )
            }
        }
    }

    private fun filterArtForms(query: String, category: String) {
        val filtered = allArtForms.filter { artForm ->
            val matchesQuery = query.isEmpty() ||
                    artForm.name.lowercase().contains(query.lowercase()) ||
                    artForm.region.lowercase().contains(query.lowercase()) ||
                    artForm.category.displayName.lowercase().contains(query.lowercase()) ||
                    artForm.tags.any { it.lowercase().contains(query.lowercase()) }

            val matchesCategory = category == "ALL" ||
                    artForm.category.name == category

            matchesQuery && matchesCategory
        }

        adapter.submitList(filtered)
        updateEmptyState(filtered.isEmpty())
    }

    private fun updateEmptyState(isEmpty: Boolean) {
        binding.llEmptyState.visibility = if (isEmpty) View.VISIBLE else View.GONE
        binding.rvArtForms.visibility = if (isEmpty) View.GONE else View.VISIBLE
    }

    private fun openYouTube(url: String) {
        if (url.isNotEmpty() && !url.contains("example")) {
            try {
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
                startActivity(intent)
            } catch (e: Exception) {
                // Handle exception
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
