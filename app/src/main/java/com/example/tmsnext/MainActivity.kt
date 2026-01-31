package com.example.tmsnext

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.addTextChangedListener
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.tmsnext.databinding.ActivityMainBinding
import com.example.tmsnext.presentation.SearchAdapter
import com.example.tmsnext.presentation.SearchUiState
import com.example.tmsnext.presentation.SearchViewModel
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private val viewModel: SearchViewModel by viewModels()

    // 👇 ВОТ ЗДЕСЬ
    private val adapter = SearchAdapter { selectedItem ->
        Toast.makeText(
            this,
            "Вы выбрали: $selectedItem",
            Toast.LENGTH_SHORT
        ).show()
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter

        binding.etSearch.addTextChangedListener {
            viewModel.onQueryChanged(it.toString())
        }

        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect { state ->
                    render(state)
                }
            }
        }
    }

    private fun render(state: SearchUiState) {
        binding.progressBar.visibility =
            if (state is SearchUiState.Loading) View.VISIBLE else View.GONE

        when (state) {
            is SearchUiState.Success -> {
                adapter.submitList(state.data)
                binding.textMessage.visibility = View.GONE
            }

            is SearchUiState.Empty -> {
                adapter.submitList(emptyList())
                binding.textMessage.text = "Ничего не найдено"
                binding.textMessage.visibility = View.VISIBLE
            }

            is SearchUiState.Error -> {
                adapter.submitList(emptyList())
                binding.textMessage.text = state.message
                binding.textMessage.visibility = View.VISIBLE
            }

            SearchUiState.Idle -> Unit
            SearchUiState.Loading -> Unit
        }
    }
}
