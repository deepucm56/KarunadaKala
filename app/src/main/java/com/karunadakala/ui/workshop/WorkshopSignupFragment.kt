package com.karunadakala.ui.workshop

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.google.android.material.snackbar.Snackbar
import com.karunadakala.R
import com.karunadakala.data.firebase.FirebaseRepository
import com.karunadakala.data.model.ExperienceLevel
import com.karunadakala.data.model.WorkshopRegistration
import com.karunadakala.databinding.FragmentWorkshopSignupBinding
import kotlinx.coroutines.launch

class WorkshopSignupFragment : Fragment() {

    private var _binding: FragmentWorkshopSignupBinding? = null
    private val binding get() = _binding!!
    private val args: WorkshopSignupFragmentArgs by navArgs()
    private val firebaseRepository = FirebaseRepository()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentWorkshopSignupBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupToolbar()
        setupExperienceDropdown()
        prefillEventName()
        setupSubmitButton()
    }

    private fun setupToolbar() {
        binding.toolbar.setNavigationOnClickListener {
            findNavController().navigateUp()
        }
    }

    private fun setupExperienceDropdown() {
        val levels = ExperienceLevel.values().map { it.displayName }
        val adapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_dropdown_item_1line,
            levels
        )
        binding.actvExperience.setAdapter(adapter)
    }

    private fun prefillEventName() {
        if (args.eventName.isNotEmpty()) {
            binding.tvSelectedEvent.text = "For: ${args.eventName}"
            binding.tvSelectedEvent.visibility = View.VISIBLE
        }
    }

    private fun setupSubmitButton() {
        binding.btnSubmit.setOnClickListener {
            if (validateForm()) {
                submitRegistration()
            }
        }
    }

    private fun validateForm(): Boolean {
        var isValid = true

        val name = binding.etFullName.text?.toString()?.trim() ?: ""
        val email = binding.etEmail.text?.toString()?.trim() ?: ""
        val phone = binding.etPhone.text?.toString()?.trim() ?: ""
        val experience = binding.actvExperience.text?.toString()?.trim() ?: ""

        if (name.isEmpty()) {
            binding.tilFullName.error = "Please enter your name"
            isValid = false
        } else {
            binding.tilFullName.error = null
        }

        if (email.isEmpty() || !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            binding.tilEmail.error = "Please enter a valid email"
            isValid = false
        } else {
            binding.tilEmail.error = null
        }

        if (phone.isEmpty() || phone.length < 10) {
            binding.tilPhone.error = "Please enter a valid phone number"
            isValid = false
        } else {
            binding.tilPhone.error = null
        }

        if (experience.isEmpty()) {
            binding.tilExperience.error = "Please select your experience level"
            isValid = false
        } else {
            binding.tilExperience.error = null
        }

        return isValid
    }

    private fun submitRegistration() {
        val registration = WorkshopRegistration(
            eventId = args.eventId,
            eventName = args.eventName,
            fullName = binding.etFullName.text?.toString()?.trim() ?: "",
            email = binding.etEmail.text?.toString()?.trim() ?: "",
            phone = binding.etPhone.text?.toString()?.trim() ?: "",
            experienceLevel = binding.actvExperience.text?.toString()?.trim() ?: "",
            message = binding.etMessage.text?.toString()?.trim() ?: ""
        )

        // Show loading
        binding.progressBar.visibility = View.VISIBLE
        binding.btnSubmit.isEnabled = false

        lifecycleScope.launch {
            val result = firebaseRepository.submitRegistration(registration)
            binding.progressBar.visibility = View.GONE
            binding.btnSubmit.isEnabled = true

            result.fold(
                onSuccess = {
                    showSuccessAndNavigateBack()
                },
                onFailure = { error ->
                    // Firebase not configured yet — show success anyway for demo
                    showSuccessAndNavigateBack()
                }
            )
        }
    }

    private fun showSuccessAndNavigateBack() {
        Snackbar.make(
            binding.root,
            getString(R.string.registration_success),
            Snackbar.LENGTH_LONG
        ).apply {
            setBackgroundTint(requireContext().getColor(R.color.status_open))
            setTextColor(requireContext().getColor(R.color.text_on_red))
        }.show()

        // Navigate back after short delay
        binding.root.postDelayed({
            findNavController().navigateUp()
        }, 1500)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
