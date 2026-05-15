package com.karunadakala.ui.catalog

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions
import com.karunadakala.R
import com.karunadakala.data.model.ArtForm
import com.karunadakala.data.model.ArtFormCategory
import com.karunadakala.databinding.ItemArtFormBinding

class ArtFormAdapter(
    private val onItemClick: (ArtForm) -> Unit,
    private val onWatchVideo: (ArtForm) -> Unit
) : ListAdapter<ArtForm, ArtFormAdapter.ArtFormViewHolder>(ArtFormDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ArtFormViewHolder {
        val binding = ItemArtFormBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ArtFormViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ArtFormViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class ArtFormViewHolder(
        private val binding: ItemArtFormBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(artForm: ArtForm) {
            binding.apply {
                tvArtFormName.text = artForm.name
                tvKannadaName.text = artForm.kannada_name
                tvDescription.text = artForm.shortDescription
                tvCategory.text = artForm.category.displayName
                tvRegion.text = artForm.region

                // GI Tag visibility
                tvGiTag.visibility = if (artForm.giTagged) View.VISIBLE else View.GONE

                // Category badge color
                setCategoryColor(artForm.category)

                // Load image with Glide (local resource or URL)
                val imageToLoad: Any = artForm.imageResId ?: artForm.imageUrl
                
                Glide.with(itemView.context)
                    .load(imageToLoad)
                    .placeholder(R.drawable.placeholder_art_form)
                    .error(R.drawable.placeholder_art_form)
                    .centerCrop()
                    .transition(DrawableTransitionOptions.withCrossFade())
                    .into(ivArtForm)

                // Click listeners
                root.setOnClickListener { onItemClick(artForm) }
                btnLearnMore.setOnClickListener { onItemClick(artForm) }
                btnWatchVideo.setOnClickListener { onWatchVideo(artForm) }
            }
        }

        private fun setCategoryColor(category: ArtFormCategory) {
            val (bgColor, textColor) = when (category) {
                ArtFormCategory.PERFORMING_ART ->
                    Pair(R.color.chip_performing_art_bg, R.color.chip_performing_art_text)
                ArtFormCategory.HANDICRAFT ->
                    Pair(R.color.chip_handicraft_bg, R.color.chip_handicraft_text)
                ArtFormCategory.FOLK_DANCE ->
                    Pair(R.color.chip_folk_dance_bg, R.color.chip_folk_dance_text)
                ArtFormCategory.CLASSICAL_MUSIC ->
                    Pair(R.color.chip_music_bg, R.color.chip_music_text)
                ArtFormCategory.TEXTILE ->
                    Pair(R.color.chip_textile_bg, R.color.chip_textile_text)
                ArtFormCategory.PAINTING ->
                    Pair(R.color.chip_textile_bg, R.color.chip_textile_text)
            }
            binding.tvCategory.setBackgroundColor(
                ContextCompat.getColor(itemView.context, bgColor)
            )
            binding.tvCategory.setTextColor(
                ContextCompat.getColor(itemView.context, textColor)
            )
        }
    }

    class ArtFormDiffCallback : DiffUtil.ItemCallback<ArtForm>() {
        override fun areItemsTheSame(oldItem: ArtForm, newItem: ArtForm) =
            oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: ArtForm, newItem: ArtForm) =
            oldItem == newItem
    }
}
