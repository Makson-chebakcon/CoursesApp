package com.example.profile

import android.content.Context
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.profile.databinding.FragmentProfileBinding
import com.example.profile.navigate.ProfileNavigateToolBar
import com.example.profile.ui.ProfileUiScreen
import dagger.android.support.AndroidSupportInjection
import javax.inject.Inject


class ProfileFragment : Fragment() {

    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!

    @Inject
    lateinit var navigator: ProfileNavigateToolBar

    override fun onAttach(context: Context) {
        AndroidSupportInjection.inject(this)
        super.onAttach(context)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.profileComposeView.setContent {
            ProfileUiScreen(
                onItemSelected = { index ->
                    navigator.navToolBar(
                        requireActivity(),
                        selectItem = index
                    )
                },
                selectedIndex = 2
            )
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

}