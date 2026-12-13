package me.bpxdevjr.library.dto.categorie

data class CategorieResponse(
    val id: Int,
    val nom: String,
    val description: String? = null,
)
