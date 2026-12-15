package me.bpxdevjr.library.dto.livre

data class LivreResponse(
    val id: Int,
    val titre: String,
    val isbn: String,
    val anneePublication: Int,
    val auteur: String,
    val categories: List<String>
)
