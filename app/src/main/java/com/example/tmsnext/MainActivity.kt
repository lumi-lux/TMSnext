package com.example.tmsnext


import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.tmsnext.data.repository.ShoppingRepositoryImpl
import com.example.tmsnext.databinding.ActivityMainBinding
import com.example.tmsnext.domain.usecase.AddItemUseCase
import com.example.tmsnext.domain.usecase.UpdateItemUseCase
import com.example.tmsnext.presentation.ShoppingAdapter
import com.example.tmsnext.presentation.ShoppingViewModel

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var viewModel: ShoppingViewModel
    private lateinit var adapter: ShoppingAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val repository = ShoppingRepositoryImpl()
        val addUseCase = AddItemUseCase(repository)
        val updateUseCase = UpdateItemUseCase(repository)

        viewModel = ShoppingViewModel(addUseCase, updateUseCase, repository)

        adapter = ShoppingAdapter { item, isBought ->
            viewModel.toggleBought(item, isBought)
        }

        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter

        viewModel.items.observe(this) {
            adapter.submitList(it)
        }

        binding.btnAdd.setOnClickListener {
            val text = binding.etItem.text?.toString().orEmpty()
            viewModel.addItem(text)
            binding.etItem.text?.clear()
        }
    }
}