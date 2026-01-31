package com.example.tmsnext

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.tmsnext.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val adapter = PostAdapter { post ->
        Toast.makeText(
            this,
            "Нажата кнопка: ${post.text}",
            Toast.LENGTH_SHORT
        ).show()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter
        binding.recyclerView.addItemDecoration(
            VerticalSpaceItemDecoration(20.dp)
        )

        adapter.submitList(createList())

        binding.btnUpdate.setOnClickListener {
            adapter.submitList(createNewList())
        }
    }
    private fun createList() = listOf(
        Post.TextPost(1, "Ivan", "Hello"),
        Post.ImagePost(2, "https://picsum.photos/300", "Image post"),
        Post.TextButtonPost(3, "Click me", "Button")
    )

    private fun createNewList() = listOf(
        Post.TextPost(1, "Ivan", "Updated text"),
        Post.TextButtonPost(3, "Another post", "OK")
    )
}