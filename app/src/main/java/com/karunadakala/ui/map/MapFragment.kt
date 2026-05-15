package com.karunadakala.ui.map

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.bumptech.glide.Glide
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.BitmapDescriptorFactory
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MapStyleOptions
import com.google.android.gms.maps.model.Marker
import com.google.android.gms.maps.model.MarkerOptions
import com.karunadakala.R
import com.karunadakala.data.model.Artisan
import com.karunadakala.data.model.ArtFormCategory
import com.karunadakala.data.model.ArtisanType
import com.karunadakala.data.repository.ArtisanRepository
import com.karunadakala.databinding.FragmentMapBinding

class MapFragment : Fragment(), OnMapReadyCallback {

    private var _binding: FragmentMapBinding? = null
    private val binding get() = _binding!!

    private var googleMap: GoogleMap? = null
    private var allArtisans: List<Artisan> = emptyList()
    private var selectedCategory: String = "ALL"
    private val markerArtisanMap = mutableMapOf<Marker, Artisan>()

    // Karnataka center
    private val karnatakaCenter = LatLng(15.3173, 75.7139)

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMapBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        allArtisans = ArtisanRepository.getAllArtisans()

        val mapFragment = childFragmentManager
            .findFragmentById(R.id.mapView) as SupportMapFragment
        mapFragment.getMapAsync(this)

        setupSearch()
        setupFilterChips()

        binding.fabLocation.setOnClickListener { centerOnKarnataka() }
        binding.btnMyLocation.setOnClickListener { requestLocation() }
        binding.btnCloseCard.setOnClickListener { hideArtisanCard() }
    }

    override fun onMapReady(map: GoogleMap) {
        googleMap = map

        // Map styling
        try {
            map.setMapStyle(
                MapStyleOptions.loadRawResourceStyle(requireContext(), R.raw.map_style_karnataka)
            )
        } catch (e: Exception) {
            // Default style if raw resource not found
        }

        // UI settings
        map.uiSettings.apply {
            isZoomControlsEnabled = false
            isCompassEnabled = true
            isMyLocationButtonEnabled = false
        }

        // Center on Karnataka
        map.moveCamera(CameraUpdateFactory.newLatLngZoom(karnatakaCenter, 6.5f))

        // Add markers
        addArtisanMarkers(allArtisans)

        // Marker click
        map.setOnMarkerClickListener { marker ->
            val artisan = markerArtisanMap[marker]
            artisan?.let { showArtisanCard(it) }
            true
        }

        // Map click hides card
        map.setOnMapClickListener { hideArtisanCard() }

        // Request location if permitted
        requestLocation()
    }

    private fun addArtisanMarkers(artisans: List<Artisan>) {
        googleMap?.let { map ->
            map.clear()
            markerArtisanMap.clear()

            artisans.forEach { artisan ->
                val position = LatLng(artisan.latitude, artisan.longitude)
                val hue = when (artisan.type) {
                    ArtisanType.WORKSHOP -> BitmapDescriptorFactory.HUE_RED
                    ArtisanType.PERFORMANCE -> BitmapDescriptorFactory.HUE_YELLOW
                    ArtisanType.ARTISAN -> BitmapDescriptorFactory.HUE_ORANGE
                }
                val marker = map.addMarker(
                    MarkerOptions()
                        .position(position)
                        .title(artisan.name)
                        .snippet(artisan.artForm)
                        .icon(BitmapDescriptorFactory.defaultMarker(hue))
                )
                marker?.let { markerArtisanMap[it] = artisan }
            }
        }
    }

    private fun showArtisanCard(artisan: Artisan) {
        binding.artisanCard.visibility = View.VISIBLE

        binding.tvArtisanCardName.text = artisan.name
        binding.tvArtisanCardArtForm.text = "Lead Artisan · ${artisan.artForm}"
        binding.tvArtisanCardRating.text = artisan.rating.toString()
        binding.tvArtisanCardReviews.text = "(${artisan.reviewCount} Reviews)"
        binding.tvCardStatus.text = if (artisan.isOpen) "OPEN" else "CLOSED"
        binding.tvCardStatus.backgroundTintList = ContextCompat.getColorStateList(
            requireContext(),
            if (artisan.isOpen) R.color.status_open else R.color.status_closed
        )

        if (artisan.profileImageUrl.isNotEmpty()) {
            Glide.with(requireContext())
                .load(artisan.profileImageUrl)
                .centerCrop()
                .into(binding.ivArtisanCardImage)
        }

        binding.btnViewProfile.setOnClickListener {
            val action = MapFragmentDirections.actionMapToArtisanDetail(artisan.id)
            findNavController().navigate(action)
        }

        // Animate card in
        binding.artisanCard.apply {
            translationY = 200f
            alpha = 0f
            animate().translationY(0f).alpha(1f).setDuration(300).start()
        }

        // Pan map to show artisan + card
        googleMap?.animateCamera(
            CameraUpdateFactory.newLatLngZoom(LatLng(artisan.latitude, artisan.longitude), 12f)
        )
    }

    private fun hideArtisanCard() {
        binding.artisanCard.animate()
            .translationY(200f)
            .alpha(0f)
            .setDuration(200)
            .withEndAction { binding.artisanCard.visibility = View.GONE }
            .start()
    }

    private fun setupSearch() {
        binding.etMapSearch.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                val query = s?.toString() ?: ""
                filterArtisans(query, selectedCategory)
            }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })
    }

    private fun setupFilterChips() {
        val chips = listOf(
            binding.chipMapAll,
            binding.chipMapHandicraft,
            binding.chipMapTextile,
            binding.chipMapPerforming
        )

        chips.forEach { chip ->
            chip.setOnClickListener {
                selectedCategory = chip.tag.toString()
                updateMapChipSelection(chips, chip)
                filterArtisans(binding.etMapSearch.text?.toString() ?: "", selectedCategory)
            }
        }
    }

    private fun updateMapChipSelection(chips: List<TextView>, selected: TextView) {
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

    private fun filterArtisans(query: String, category: String) {
        val filtered = allArtisans.filter { artisan ->
            val matchesQuery = query.isEmpty() ||
                    artisan.name.lowercase().contains(query.lowercase()) ||
                    artisan.artForm.lowercase().contains(query.lowercase()) ||
                    artisan.district.lowercase().contains(query.lowercase())

            val matchesCategory = when (category) {
                "ALL" -> true
                "HANDICRAFT" -> artisan.artFormCategory == ArtFormCategory.HANDICRAFT
                "TEXTILE" -> artisan.artFormCategory == ArtFormCategory.TEXTILE
                "PERFORMING_ART" -> artisan.artFormCategory == ArtFormCategory.PERFORMING_ART
                else -> true
            }

            matchesQuery && matchesCategory
        }

        addArtisanMarkers(filtered)
    }

    private fun centerOnKarnataka() {
        googleMap?.animateCamera(
            CameraUpdateFactory.newLatLngZoom(karnatakaCenter, 6.5f)
        )
    }

    private fun requestLocation() {
        if (ActivityCompat.checkSelfPermission(
                requireContext(),
                Manifest.permission.ACCESS_FINE_LOCATION
            ) == PackageManager.PERMISSION_GRANTED
        ) {
            googleMap?.isMyLocationEnabled = true
        } else {
            requestPermissions(
                arrayOf(Manifest.permission.ACCESS_FINE_LOCATION),
                LOCATION_PERMISSION_REQUEST
            )
        }
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        if (requestCode == LOCATION_PERMISSION_REQUEST &&
            grantResults.isNotEmpty() &&
            grantResults[0] == PackageManager.PERMISSION_GRANTED
        ) {
            if (ActivityCompat.checkSelfPermission(
                    requireContext(),
                    Manifest.permission.ACCESS_FINE_LOCATION
                ) == PackageManager.PERMISSION_GRANTED
            ) {
                googleMap?.isMyLocationEnabled = true
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        private const val LOCATION_PERMISSION_REQUEST = 1001
    }
}
