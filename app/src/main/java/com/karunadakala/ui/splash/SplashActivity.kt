package com.karunadakala.ui.splash

import android.animation.AnimatorSet
import android.animation.ObjectAnimator
import android.content.Intent
import android.os.Bundle
import android.view.animation.DecelerateInterpolator
import android.view.animation.OvershootInterpolator
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.karunadakala.R
import com.karunadakala.databinding.ActivitySplashBinding
import com.karunadakala.ui.MainActivity
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class SplashActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySplashBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySplashBinding.inflate(layoutInflater)
        setContentView(binding.root)

        window.statusBarColor = getColor(R.color.bg_splash)
        window.navigationBarColor = getColor(R.color.bg_splash)

        startAnimations()
    }

    private fun startAnimations() {
        // Flag animation - scale + fade in
        val flagScaleX = ObjectAnimator.ofFloat(binding.ivKarnatakaFlag, "scaleX", 0.6f, 1f)
        val flagScaleY = ObjectAnimator.ofFloat(binding.ivKarnatakaFlag, "scaleY", 0.6f, 1f)
        val flagAlpha = ObjectAnimator.ofFloat(binding.ivKarnatakaFlag, "alpha", 0f, 1f)
        flagScaleX.interpolator = OvershootInterpolator(1.2f)
        flagScaleY.interpolator = OvershootInterpolator(1.2f)

        val flagSet = AnimatorSet().apply {
            playTogether(flagScaleX, flagScaleY, flagAlpha)
            duration = 700
            startDelay = 200
        }

        // App name slide up
        val nameTranslate = ObjectAnimator.ofFloat(binding.tvAppName, "translationY", 30f, 0f)
        val nameAlpha = ObjectAnimator.ofFloat(binding.tvAppName, "alpha", 0f, 1f)
        val nameSet = AnimatorSet().apply {
            playTogether(nameTranslate, nameAlpha)
            duration = 500
            startDelay = 800
            interpolator = DecelerateInterpolator()
        }

        // Kannada text
        val kannadaAlpha = ObjectAnimator.ofFloat(binding.tvKannada, "alpha", 0f, 1f)
        val kannadaTranslate = ObjectAnimator.ofFloat(binding.tvKannada, "translationY", 20f, 0f)
        val kannadaSet = AnimatorSet().apply {
            playTogether(kannadaAlpha, kannadaTranslate)
            duration = 400
            startDelay = 1100
        }

        // Tagline
        val taglineAlpha = ObjectAnimator.ofFloat(binding.tvTagline, "alpha", 0f, 1f)
        val taglineSet = AnimatorSet().apply {
            play(taglineAlpha)
            duration = 400
            startDelay = 1300
        }

        // Divider line scale
        val dividerScale = ObjectAnimator.ofFloat(binding.dividerLine, "scaleX", 0f, 1f)
        val dividerAlpha = ObjectAnimator.ofFloat(binding.dividerLine, "alpha", 0f, 1f)
        val dividerSet = AnimatorSet().apply {
            playTogether(dividerScale, dividerAlpha)
            duration = 400
            startDelay = 1500
        }

        // Loading dots
        val dotsAlpha = ObjectAnimator.ofFloat(binding.llLoadingDots, "alpha", 0f, 1f)
        val dotsSet = AnimatorSet().apply {
            play(dotsAlpha)
            duration = 300
            startDelay = 1700
        }

        // Play all
        AnimatorSet().apply {
            playTogether(flagSet, nameSet, kannadaSet, taglineSet, dividerSet, dotsSet)
            start()
        }

        // Navigate to MainActivity after delay
        lifecycleScope.launch {
            delay(2800)
            navigateToMain()
        }
    }

    private fun navigateToMain() {
        val intent = Intent(this, MainActivity::class.java)
        startActivity(intent)
        overridePendingTransition(R.anim.fade_in, R.anim.fade_out)
        finish()
    }
}
