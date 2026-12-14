package me.bpxdevjr.library.services

import me.bpxdevjr.library.dto.emprunt.EmpruntRequest
import me.bpxdevjr.library.dto.emprunt.EmpruntResponse
import me.bpxdevjr.library.entities.Emprunt
import me.bpxdevjr.library.exceptions.ApiException
import me.bpxdevjr.library.repositories.ClientRepository
import me.bpxdevjr.library.repositories.EmpruntRepository
import me.bpxdevjr.library.repositories.LivreRepository
import org.springframework.data.repository.findByIdOrNull
import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service
import java.time.LocalDate


@Service
class EmpruntService(
    private val empruntRepository: EmpruntRepository,
    private val livreRepository: LivreRepository,
    private val clientRepository: ClientRepository
) {

    private fun toEmpruntResponse(emprunt: Emprunt): EmpruntResponse {
        return EmpruntResponse(
            id = emprunt.id ?: throw ApiException("id must not be null", HttpStatus.BAD_REQUEST),
            client = "${emprunt.client.nom} ${emprunt.client.prenom}",
            livre = emprunt.livre.titre,
            dateRetour = emprunt.dateRetour,
            dateEcheance = emprunt.dateEcheance,
            dateEmprunt = emprunt.dateEmprunt,
        )
    }

    fun getEmprunts(): List<EmpruntResponse> {
        return empruntRepository.findAll().map { emprunt -> toEmpruntResponse(emprunt) }
    }

    fun getEmpruntById(id: Int): EmpruntResponse {
        val emprunt =
            empruntRepository.findByIdOrNull(id) ?: throw ApiException("Emprunt not found", HttpStatus.NOT_FOUND)
        return toEmpruntResponse(emprunt)
    }

    fun deleteEmpruntById(id: Int) {
        val emprunt =
            empruntRepository.findByIdOrNull(id) ?: throw ApiException("Emprunt not found", HttpStatus.NOT_FOUND)

        if (emprunt.dateRetour == null) {
            throw ApiException("Cannot delete a non returned emprunt", HttpStatus.CONFLICT)
        }

        empruntRepository.delete(emprunt)
    }

    fun createEmprunt(request: EmpruntRequest): EmpruntResponse {

        val client = clientRepository.findByIdOrNull(request.clientId) ?: throw ApiException("Client not found", HttpStatus.NOT_FOUND)
        val livre = livreRepository.findByIdOrNull(request.livreId) ?: throw ApiException("Livre not found", HttpStatus.NOT_FOUND)

        if (empruntRepository.existsByLivreIdAndDateRetourIsNull(request.livreId)) {
            throw ApiException("Book is already borrowed", HttpStatus.CONFLICT)
        }

        val dateEmprunt = LocalDate.now()
        val dateEcheance = dateEmprunt.plusDays(14)

        val emprunt = Emprunt(
            client = client,
            livre = livre,
            dateEmprunt = dateEmprunt,
            dateEcheance = dateEmprunt.plusDays(14),
            dateRetour = null,
        )

        val savedEmprunt = empruntRepository.save(emprunt)
        return toEmpruntResponse(savedEmprunt)
    }

    fun returnEmprunt(id: Int): EmpruntResponse {
        val emprunt = empruntRepository.findByIdOrNull(id)
            ?: throw ApiException("Emprunt not found", HttpStatus.NOT_FOUND)

        if (emprunt.dateRetour != null) {
            throw ApiException("This book has already been returned", HttpStatus.CONFLICT)
        }

        emprunt.dateRetour = LocalDate.now()

        val updatedEmprunt = empruntRepository.save(emprunt)

        return toEmpruntResponse(updatedEmprunt)
    }
}