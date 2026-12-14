package me.bpxdevjr.library.dto.emprunt

import java.time.LocalDate

data class EmpruntResponse(
    val id: Int,
    val client: String,
    val livre: String,
    val dateEmprunt: LocalDate,
    val dateEcheance: LocalDate,
    val dateRetour: LocalDate?
)
