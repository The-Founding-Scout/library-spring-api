package me.bpxdevjr.library.dto

data class LivreRequest(
    val titre: String,
    val isbn: String,
    val anneePublication: Int,
    val auteurId: Int,
    val categorieIds: List<Int>
)
