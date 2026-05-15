package com.karunadakala.ui.events

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions
import com.karunadakala.R
import com.karunadakala.data.model.EventType
import com.karunadakala.data.model.KalaEvent
import com.karunadakala.databinding.ItemEventBinding
import java.text.SimpleDateFormat
import java.util.Locale

class EventAdapter(
    private val onRegisterClick: (KalaEvent) -> Unit
) : ListAdapter<KalaEvent, EventAdapter.EventViewHolder>(EventDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EventViewHolder {
        val binding = ItemEventBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return EventViewHolder(binding)
    }

    override fun onBindViewHolder(holder: EventViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class EventViewHolder(
        private val binding: ItemEventBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(event: KalaEvent) {
            binding.apply {
                tvEventTitle.text = event.title
                tvEventArtForm.text = event.artForm
                tvEventType.text = event.type.displayName
                tvEventTime.text = event.time
                tvEventVenue.text = "${event.venue}, ${event.district}"
                tvEventDateOverlay.text = formatDate(event.date)

                // Capacity
                val spots = event.capacity - event.registeredCount
                tvCapacity.text = "$spots spots remaining"

                // Instructor
                if (event.instructorName.isNotEmpty()) {
                    tvInstructor.text = "Instructor: ${event.instructorName}"
                    tvInstructor.visibility = android.view.View.VISIBLE
                }

                // Free / Price tag
                tvFreeTag.text = if (event.isFree) "FREE" else "₹${event.price.toInt()}"
                tvFreeTag.setBackgroundResource(
                    if (event.isFree) R.drawable.bg_free_tag else R.drawable.bg_paid_tag
                )

                // Event type chip color
                setTypeChipColor(event.type)

                // Image
                Glide.with(itemView.context)
                    .load(event.imageUrl)
                    .placeholder(R.drawable.placeholder_event)
                    .error(R.drawable.placeholder_event)
                    .centerCrop()
                    .transition(DrawableTransitionOptions.withCrossFade())
                    .into(ivEventImage)

                btnRegister.setOnClickListener { onRegisterClick(event) }
            }
        }

        private fun setTypeChipColor(type: EventType) {
            val (bgColor, textColor) = when (type) {
                EventType.WORKSHOP -> Pair(R.color.chip_handicraft_bg, R.color.chip_handicraft_text)
                EventType.PERFORMANCE -> Pair(R.color.chip_performing_art_bg, R.color.chip_performing_art_text)
                EventType.FESTIVAL -> Pair(R.color.chip_folk_dance_bg, R.color.chip_folk_dance_text)
                EventType.EXHIBITION -> Pair(R.color.chip_music_bg, R.color.chip_music_text)
            }
            binding.tvEventType.apply {
                setBackgroundColor(
                    androidx.core.content.ContextCompat.getColor(context, bgColor)
                )
                setTextColor(
                    androidx.core.content.ContextCompat.getColor(context, textColor)
                )
            }
        }

        private fun formatDate(dateStr: String): String {
            return try {
                val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
                val date = sdf.parse(dateStr)
                val outputSdf = SimpleDateFormat("d MMM yyyy", Locale.getDefault())
                outputSdf.format(date!!)
            } catch (e: Exception) {
                dateStr
            }
        }
    }

    class EventDiffCallback : DiffUtil.ItemCallback<KalaEvent>() {
        override fun areItemsTheSame(oldItem: KalaEvent, newItem: KalaEvent) =
            oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: KalaEvent, newItem: KalaEvent) =
            oldItem == newItem
    }
}
