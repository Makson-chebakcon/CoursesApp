package com.example.favourite

import android.content.Context
import android.os.Build
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.annotation.RequiresApi
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.ViewModelProvider
import com.example.favourite.databinding.FragmentFavouriteBinding
import com.example.favourite.navigate.FavouriteNavigateToolBar
import com.example.favourite.state.FavouriteEvent
import com.example.favourite.ui.FavouriteUiScreen
import com.example.favourite.vm.FavouriteViewModel
import dagger.android.support.AndroidSupportInjection
import javax.inject.Inject

class FavouriteFragment : Fragment() {

    private var _binding: FragmentFavouriteBinding? = null
    private val binding get() = _binding!!

    @Inject
    lateinit var factory: ViewModelProvider.Factory

    @Inject
    lateinit var navigator: FavouriteNavigateToolBar

    private val viewModel: FavouriteViewModel by lazy {
        ViewModelProvider(this, factory)[FavouriteViewModel::class.java]
    }


    override fun onAttach(context: Context) {
        AndroidSupportInjection.inject(this)
        super.onAttach(context)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentFavouriteBinding.inflate(inflater, container, false)
        return binding.root
    }


    @RequiresApi(Build.VERSION_CODES.O)
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        

        binding.favouriteComposeView.setContent {

            val state by viewModel.state.collectAsState()

            FavouriteUiScreen(
                itemsCourse = state.courses,
                onItemSelected = { index ->
                    navigator.navToolBar(
                        requireActivity(),
                        selectItem = index
                    )
                },
                selectedIndex = state.selectedIndex,
                onFavouriteClick = {id ->
                    viewModel.onEvent(FavouriteEvent.FavouriteClicked(id))
                }
            )
        }

    }



    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}