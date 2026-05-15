package com.karunadakala.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.karunadakala.R
import com.karunadakala.databinding.ActivityMainBinding
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.common.MediaItem

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var navController: NavController
    private var player: ExoPlayer? = null
    private var isPlaying = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        window.statusBarColor = getColor(R.color.karnataka_red)

        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.navHostFragment) as NavHostFragment
        navController = navHostFragment.navController

        // Setup Bottom Navigation with Navigation Component
        binding.bottomNavigationView.setupWithNavController(navController)

        setupAudioPlayer()

        // Handle back stack for bottom nav
        navController.addOnDestinationChangedListener { _, destination, _ ->
            when (destination.id) {
                R.id.catalogFragment,
                R.id.mapFragment,
                R.id.eventsFragment,
                R.id.profileFragment -> {
                    // Show bottom nav on main tabs
                    binding.bottomNavigationView.visibility =
                        android.view.View.VISIBLE
                    binding.navDivider.visibility = android.view.View.VISIBLE
                    binding.btnPlayPause.visibility = android.view.View.VISIBLE
                }
                else -> {
                    // Hide bottom nav on detail screens
                    binding.bottomNavigationView.visibility =
                        android.view.View.GONE
                    binding.navDivider.visibility = android.view.View.GONE
                    binding.btnPlayPause.visibility = android.view.View.GONE
                }
            }
        }
    }

    private fun setupAudioPlayer() {
        player = ExoPlayer.Builder(this).build()
        val mediaItem = MediaItem.fromUri("android.resource://${packageName}/${R.raw.karnatakageethe}")
        player?.setMediaItem(mediaItem)
        player?.prepare()

        binding.btnPlayPause.setOnClickListener {
            if (isPlaying) {
                player?.pause()
                binding.btnPlayPause.setImageResource(R.drawable.ic_play)
            } else {
                player?.play()
                binding.btnPlayPause.setImageResource(R.drawable.ic_pause)
            }
            isPlaying = !isPlaying
        }
    }

    override fun onStop() {
        super.onStop()
        player?.release()
        player = null
    }

    override fun onSupportNavigateUp(): Boolean {
        return navController.navigateUp() || super.onSupportNavigateUp()
    }
}
