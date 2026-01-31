package com.example.tmsnext


import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.tmsnext.databinding.ActivityMainBinding


class MainActivity : ComponentActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: ItemAdapter
    private val items = mutableListOf<Item>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.i("MyApp", "onCreate called")

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = ItemAdapter()

        with(binding.recyclerView) {
            layoutManager = LinearLayoutManager(this@MainActivity)
            this.adapter = adapter
        }

        binding.buttonAdd.setOnClickListener {
            val newItem = Item("Новый элемент ${items.size + 1}")
            items.add(newItem)
            adapter.submitList(items) // Используем submitList вместо updateList
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
    }

    override fun onDestroy() {
        super.onDestroy()
    }
}