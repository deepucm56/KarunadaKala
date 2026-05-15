package com.karunadakala.ui.catalog

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.bumptech.glide.Glide
import com.karunadakala.data.repository.ArtFormRepository
import com.karunadakala.databinding.FragmentArtFormDetailBinding

class ArtFormDetailFragment : Fragment() {

    private var _binding: FragmentArtFormDetailBinding? = null
    private val binding get() = _binding!!
    private val args: ArtFormDetailFragmentArgs by navArgs()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentArtFormDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val artForm = ArtFormRepository.getArtFormById(args.artFormId)
        artForm?.let { form ->
            binding.apply {
                tvDetailName.text = form.name
                tvDetailKannada.text = form.kannada_name
                tvDetailCategory.text = form.category.displayName
                tvDetailRegion.text = "📍 ${form.region}"
                tvDetailOrigin.text = "Origin: ${form.origin}"
                tvDetailDescription.text = form.fullDescription
                tvDetailHistory.text = form.history
                tvDetailSignificance.text = form.significance

                // Tags
                val tagsText = form.tags.joinToString(" · ")
                tvDetailTags.text = tagsText

                // Featured Artists
                if (form.featuredArtists.isNotEmpty()) {
                    tvFeaturedArtists.text = form.featuredArtists.joinToString(", ")
                    llFeaturedArtists.visibility = View.VISIBLE
                }

                // GI + UNESCO badges
                tvGiTagDetail.visibility = if (form.giTagged) View.VISIBLE else View.GONE
                tvUnescoTag.visibility = if (form.isUnescoRecognized) View.VISIBLE else View.GONE

                // Load image
                val imageToLoad: Any = form.imageResId ?: form.imageUrl
                Glide.with(requireContext())
                    .load(imageToLoad)
                    .centerCrop()
                    .into(ivDetailHero)

                // Watch Video
                btnDetailWatchVideo.setOnClickListener {
                    if (form.videoUrl.isNotEmpty() && !form.videoUrl.contains("example")) {
                        startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(form.videoUrl)))
                    }
                }

                // Toolbar back
                toolbar.setNavigationOnClickListener {
                    findNavController().navigateUp()
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
