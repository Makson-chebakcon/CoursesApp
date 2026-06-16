package com.example.auth

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.ViewModelProvider
import com.example.auth.databinding.FragmentAuthBinding
import com.example.auth.event.AuthActionEvent
import com.example.auth.event.AuthInputEvent
import com.example.auth.navigate.AuthNavigator
import com.example.auth.vm.AuthViewModel
import dagger.android.support.AndroidSupportInjection
import javax.inject.Inject

class AuthFragment : Fragment() {

    private var _binding: FragmentAuthBinding? = null
    private val binding get() = _binding!!

    @Inject
    lateinit var factory: ViewModelProvider.Factory

    @Inject
    lateinit var navigator: AuthNavigator

    private lateinit var viewModel: AuthViewModel

    override fun onAttach(context: Context) {
        AndroidSupportInjection.inject(this)
        super.onAttach(context)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentAuthBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel = ViewModelProvider(this, factory)[AuthViewModel::class.java]
        binding.authComposeView.setContent {

            val state by viewModel.state.collectAsState()

            AuthorizationUiScreen(
                state = state,

                onLoginClick = {
                    viewModel.onAction(AuthActionEvent.LoginClicked)
                },
                onVkClick = {
                    viewModel.onAction(AuthActionEvent.VkClicked)
                },
                onOkClick = {
                    viewModel.onAction(AuthActionEvent.OkClicked)
                },
                onEmailChange = { email ->
                    viewModel.onInput(AuthInputEvent.EmailChanged(email))
                },
                onPasswordChange = { password ->
                    viewModel.onInput(AuthInputEvent.PasswordChanged(password))
                }
            )
            LaunchedEffect(Unit) {
                viewModel.effect.collect { effect ->
                    when (effect) {

                        is AuthEffect.OpenUrl -> {
                            val intent = Intent(
                                Intent.ACTION_VIEW,
                                Uri.parse(effect.url)
                            )
                            startActivity(intent)
                        }
                        is AuthEffect.NavigateToMain -> {
                            navigator.navAuthToMain(requireActivity())
                        }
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