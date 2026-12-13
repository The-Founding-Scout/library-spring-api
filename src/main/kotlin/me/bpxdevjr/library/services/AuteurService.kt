package me.bpxdevjr.library.services

import me.bpxdevjr.library.dto.auteur.AuteurRequest
import me.bpxdevjr.library.dto.auteur.AuteurResponse
import me.bpxdevjr.library.entities.Auteur
import me.bpxdevjr.library.exceptions.ApiException
import me.bpxdevjr.library.repositories.AuteurRepository
import me.bpxdevjr.library.repositories.LivreRepository
import org.springframework.data.repository.findByIdOrNull
import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service


@Service
class AuteurService(private val auteurRepository: AuteurRepository, private val livreRepository: LivreRepository) {

    private fun toAuteurResponse(auteur: Auteur): AuteurResponse {
        return AuteurResponse(
            id = auteur.id ?: throw Exception("Author has no ID"),
            nom = auteur.nom,
            prenom = auteur.prenom,
            biographie = auteur.biographie ?: ""
        )
    }

    fun getAuteurs(): List<AuteurResponse> {
        return auteurRepository.findAll().map { auteur -> toAuteurResponse(auteur) }
    }

    fun getAuteurById(id: Int): AuteurResponse {
        val auteur =
            auteurRepository.findByIdOrNull(id) ?: throw ApiException("Author does not exist", HttpStatus.NOT_FOUND)
        return toAuteurResponse(auteur)
    }

    fun deleteAuteurById(id: Int) {
        val auteur = auteurRepository.findByIdOrNull(id)
            ?: throw ApiException("Author not found", HttpStatus.NOT_FOUND)

        if (livreRepository.existsByAuteurId(id)) {
            throw ApiException(
                "Cannot delete an author who has books",
                HttpStatus.CONFLICT
            )
        }

        auteurRepository.delete(auteur)
    }

    fun createAuteur(request: AuteurRequest): AuteurResponse {

        if (request.nom.isBlank()) {
            throw ApiException("Nom cannot be blank", HttpStatus.BAD_REQUEST)
        }

        if (request.prenom.isBlank()) {
            throw ApiException("Prenom cannot be blank", HttpStatus.BAD_REQUEST)
        }

        val auteur = Auteur(
            nom = request.nom,
            prenom = request.prenom,
            biographie = request.biographie ?: ""
        )

        val savedAuteur = auteurRepository.save(auteur)

        return toAuteurResponse(savedAuteur)
    }

    fun updateAuteur(id: Int, request: AuteurRequest): AuteurResponse {
        val auteur =
            auteurRepository.findByIdOrNull(id) ?: throw ApiException("Author does not exist", HttpStatus.NOT_FOUND)

        if (request.nom.isBlank()) {
            throw ApiException("Invalid name format", HttpStatus.BAD_REQUEST)
        }

        if (request.prenom.isBlank()) {
            throw ApiException("Invalid name format", HttpStatus.BAD_REQUEST)
        }

        auteur.nom = request.nom
        auteur.prenom = request.prenom
        auteur.biographie = request.biographie ?: ""

        val updatedAuteur = auteurRepository.save(auteur)
        return toAuteurResponse(updatedAuteur)
    }
}