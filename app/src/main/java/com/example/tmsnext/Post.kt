package com.example.tmsnext

sealed class Post {
    abstract val id: Int

    data class TextPost(
        override val id: Int,
        val author: String,
        val text: String
    ) : Post()

    data class ImagePost(
        override val id: Int,
        val imageUrl: String,
        val text: String
    ) : Post()

    data class TextButtonPost(
        override val id: Int,
        val text: String,
        val buttonText: String
    ) : Post()
}
