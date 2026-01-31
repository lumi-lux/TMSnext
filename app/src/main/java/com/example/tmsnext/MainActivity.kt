package com.example.tmsnext

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.tmsnext.databinding.ActivityMainBinding
import com.google.android.material.snackbar.Snackbar

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: ItemAdapter
    private var counter = 1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = ItemAdapter(mutableListOf())
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter

        updateEmptyView()

        binding.addButton.setOnClickListener {
            val newItem = "Элемент $counter"
            adapter.addItem(newItem)
            counter++

            updateEmptyView()

            Snackbar.make(binding.recyclerView, "$newItem добавлен", Snackbar.LENGTH_LONG)
                .setAction("Отмена") {
                    adapter.removeLastItem()
                    counter--
                    updateEmptyView()
                }
                .show()
        }
    }
    private fun updateEmptyView() {
        if (adapter.itemCount == 0) {
            binding.recyclerView.visibility = View.GONE
            binding.tvEmpty.visibility = View.VISIBLE
        } else {
            binding.recyclerView.visibility = View.VISIBLE
            binding.tvEmpty.visibility = View.GONE
        }
    }
}
