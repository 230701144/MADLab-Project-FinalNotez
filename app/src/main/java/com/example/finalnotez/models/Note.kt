package com.example.finalnotez.models

import java.io.Serializable

data class Note(
    var id: String = "",
    val title: String = "",
    val content: String = "",
    val category: String = "",
    val date: String = "",
    val color: Int = 0,
    @field:JvmField
    var isFavorite: Boolean = false
) : Serializable
