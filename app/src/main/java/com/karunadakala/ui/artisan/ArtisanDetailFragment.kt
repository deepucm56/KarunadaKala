package com.karunadakala.ui.artisan

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.bumptech.glide.Glide
import com.karunadakala.R
import com.karunadakala.data.repository.ArtisanRepository
import com.karunadakala.databinding.FragmentArtisanDetailBinding

class ArtisanDetailFragment : Fragment() {

    private var _binding: FragmentArtisanDetailBinding? = null
    private val binding get() = _binding!!
    private val args: ArtisanDetailFragmentArgs by navArgs()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentArtisanDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val artisan = ArtisanRepository.getArtisanById(args.artisanId)
        artisan?.let { a ->
            binding.apply {
                tvArtisanName.text = a.name
                tvArtisanArtForm.text = a.artForm
                tvArtisanDistrict.text = "${a.district}, Karnataka"
                tvArtisanRating.text = a.rating.toString()
                tvArtisanReviews.text = "(${a.reviewCount} reviews)"
                tvExperienceYears.text = a.yearsExperience.toString()
                tvWorkshopsCount.text = a.workshopsConducted.toString()
                tvStudentsCount.text = a.studentsTrained.toString()
                tvArtisanBio.text = a.bio

                // Hero image
                if (a.profileImageUrl.isNotEmpty()) {
                    Glide.with(requireContext()).load(a.profileImageUrl).centerCrop().into(ivHeroImage)
                    Glide.with(requireContext()).load(a.profileImageUrl).centerCrop().into(ivArtisanAvatar)
                }

                // Awards
                if (a.awards.isNotEmpty()) {
                    llAwards.visibility = View.VISIBLE
                    a.awards.forEach { award ->
                        val tv = TextView(requireContext()).apply {
                            text = "🏆 $award"
                            textSize = 13f
                            setTextColor(ContextCompat.getColor(requireContext(), R.color.text_secondary))
                            typeface = androidx.core.content.res.ResourcesCompat.getFont(
                                requireContext(), R.font.poppins_regular
                            )
                            setPadding(0, 4, 0, 4)
                        }
                        llAwardsList.addView(tv)
                    }
                } else {
                    llAwards.visibility = View.GONE
                }

                // Workshop button visibility
                btnSignUpWorkshop.visibility =
                    if (a.workshopAvailable) View.VISIBLE else View.GONE

                // Click listeners
                toolbar.setNavigationOnClickListener { findNavController().navigateUp() }

                btnCallArtisan.setOnClickListener {
                    val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:${a.phone}"))
                    startActivity(intent)
                }

                btnSignUpWorkshop.setOnClickListener {
                    val action = ArtisanDetailFragmentDirections
                        .actionArtisanDetailToWorkshopSignup("", "${a.name}'s Workshop")
                    findNavController().navigate(action)
                }

                btnGetDirections.setOnClickListener {
                    val gmmIntentUri = Uri.parse("geo:${a.latitude},${a.longitude}?q=${a.location}")
                    val mapIntent = Intent(Intent.ACTION_VIEW, gmmIntentUri)
                    mapIntent.setPackage("com.google.android.apps.maps")
                    if (mapIntent.resolveActivity(requireActivity().packageManager) != null) {
                        startActivity(mapIntent)
                    } else {
                        startActivity(Intent(Intent.ACTION_VIEW, gmmIntentUri))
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
