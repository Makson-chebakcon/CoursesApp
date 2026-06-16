package com.example.mainscreen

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
import com.example.mainscreen.databinding.FragmentMainBinding
import com.example.mainscreen.navigate.MainNavigateToolBar
import com.example.mainscreen.state.MainEvent
import com.example.mainscreen.ui.MainUiScreen
import com.example.mainscreen.vm.MainViewModel
import dagger.android.support.AndroidSupportInjection
import javax.inject.Inject


class MainFragment : Fragment() {

    private var _binding: FragmentMainBinding? = null
    private val binding get() = _binding!!

    @Inject
    lateinit var factory: ViewModelProvider.Factory

    @Inject
    lateinit var navigator: MainNavigateToolBar

    private val viewModel: MainViewModel by lazy {
        ViewModelProvider(this, factory)[MainViewModel::class.java]
    }

    override fun onAttach(context: Context) {
        AndroidSupportInjection.inject(this)
        super.onAttach(context)
    }


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentMainBinding.inflate(inflater, container, false)
        return binding.root
    }

    @RequiresApi(Build.VERSION_CODES.O)
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.mainComposeView.setContent {

            val state by viewModel.state.collectAsState()

            MainUiScreen(
                query = state.query,
                onQueryChange = {
                    viewModel.onEvent(MainEvent.QueryChanged(it))
                },
                onClickFilter = {
                    viewModel.onEvent(
                        MainEvent.FilterByDateClicked
                    )
                },
                onItemSelected = { index ->
                    navigator.navToolBar(
                        requireActivity(),
                        index
                    )
                },
                selectedIndex = state.selectedIndex, //toolbar
                itemsCourse = state.courses,
                onFavouriteClick = { id ->
                    viewModel.onEvent(MainEvent.FavouriteClicked(id))
                }
            )
        }

    }


    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

}