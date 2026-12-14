package me.bpxdevjr.library.repositories

import me.bpxdevjr.library.entities.Emprunt
import org.springframework.data.jpa.repository.JpaRepository

interface EmpruntRepository: JpaRepository<Emprunt, Int> {
    fun existsByClientIdAndDateRetourIsNull(clientId: Int): Boolean
    fun existsByLivreIdAndDateRetourIsNull(livreId: Int): Boolean
    fun existsByLivreId(livreId: Int): Boolean
}