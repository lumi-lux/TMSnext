package com.example.tmsnext

import android.os.Bundle
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.tmsnext.databinding.ActivityMainBinding
import com.example.tmsnext.domain.model.LoadState
import com.example.tmsnext.presentation.LoadViewModel
import com.example.tmsnext.presentation.adapter.LoadAdapter

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: LoadViewModel by viewModels()
    private val adapter = LoadAdapter()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter

        binding.btnLoad.setOnClickListener {
            viewModel.startLoad()
        }

        viewModel.items.observe(this) { list ->
            adapter.submitList(list)

            val isLoading = list.any { it.state is LoadState.Loading }
            binding.progressBar.visibility =
                if (isLoading) View.VISIBLE else View.GONE
        }
    }
}
