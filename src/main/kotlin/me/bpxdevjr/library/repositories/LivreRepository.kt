package me.bpxdevjr.library.repositories

import me.bpxdevjr.library.entities.Livre
import org.springframework.data.jpa.repository.JpaRepository

interface LivreRepository: JpaRepository<Livre, Int> {
    fun existsByIsbn(isbn: String): Boolean
    fun existsByAuteurId(auteurId: Int): Boolean
    fun existsByCategoriesId(categorieId: Int): Boolean
}