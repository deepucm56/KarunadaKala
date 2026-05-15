package com.karunadakala.ui.profile

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.karunadakala.databinding.FragmentProfileBinding

class ProfileFragment : Fragment() {

    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Firebase Auth integration point
        // TODO: Check if user is signed in and update UI accordingly
        setupClickListeners()
    }

    private fun setupClickListeners() {
        binding.btnSignIn.setOnClickListener {
            // TODO: Launch Firebase Auth sign-in flow
            // val signInIntent = AuthUI.getInstance()
            //     .createSignInIntentBuilder()
            //     .setAvailableProviders(listOf(AuthUI.IdpConfig.GoogleBuilder().build()))
            //     .build()
            // startActivityForResult(signInIntent, RC_SIGN_IN)
            showComingSoon()
        }

        binding.cardMyRegistrations.setOnClickListener {
            showComingSoon()
        }

        binding.cardSavedArtisans.setOnClickListener {
            showComingSoon()
        }

        binding.cardAbout.setOnClickListener {
            showAboutDialog()
        }
    }

    private fun showComingSoon() {
        com.google.android.material.snackbar.Snackbar.make(
            binding.root,
            "Coming soon! Sign-in with Firebase Auth.",
            com.google.android.material.snackbar.Snackbar.LENGTH_SHORT
        ).show()
    }

    private fun showAboutDialog() {
        androidx.appcompat.app.AlertDialog.Builder(requireContext())
            .setTitle("About Karunada Kala")
            .setMessage(
                "Karunada Kala is a cultural discovery and preservation platform for Karnataka's rich art heritage.\n\n" +
                "It maps local artisans and performance troupes, connects learners with Guru-Shishya workshops, " +
                "and keeps alive the traditions of Yakshagana, Dollu Kunitha, Channapatna Toys, Ilkal Sarees, " +
                "Bidriware, and many more.\n\n" +
                "Version 1.0 · MindMatrix VTU Internship Project"
            )
            .setPositiveButton("Close", null)
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
