package me.bpxdevjr.library.services

import me.bpxdevjr.library.dto.LivreRequest
import me.bpxdevjr.library.dto.livre.LivreResponse
import me.bpxdevjr.library.entities.Livre
import me.bpxdevjr.library.exceptions.ApiException
import me.bpxdevjr.library.repositories.AuteurRepository
import me.bpxdevjr.library.repositories.CategorieRepository
import me.bpxdevjr.library.repositories.EmpruntRepository
import me.bpxdevjr.library.repositories.LivreRepository
import org.springframework.data.repository.findByIdOrNull
import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional


@Service
class LivreService(
    private val livreRepository: LivreRepository,
    private val auteurRepository: AuteurRepository,
    private val empruntRepository: EmpruntRepository,
    private val categorieRepository: CategorieRepository
) {

    private fun toLivreResponse(livre: Livre): LivreResponse {
        return LivreResponse(
            id = livre.id ?: throw Exception("Book has no ID"),
            titre = livre.titre,
            isbn = livre.isbn,
            anneePublication = livre.anneePublication,
            auteur = "${livre.auteur.prenom} ${livre.auteur.nom}",
            categories = livre.categories.map { categorie -> categorie.nom }
        )
    }

    fun getBooks(): List<LivreResponse> {
        return livreRepository.findAll().map { livre -> toLivreResponse(livre) }
    }

    fun getBookById(id: Int): LivreResponse {
        val livre = livreRepository.findByIdOrNull(id) ?: throw ApiException("Book not found", HttpStatus.NOT_FOUND)
        return toLivreResponse(livre)
    }

    fun deleteBookById(id: Int) {
        val livre = livreRepository.findByIdOrNull(id)
            ?: throw ApiException("Book not found", HttpStatus.NOT_FOUND)

        if (empruntRepository.existsByLivreId(id)) {
            throw ApiException(
                "Cannot delete a book with loan history",
                HttpStatus.CONFLICT
            )
        }

        livreRepository.delete(livre)
    }

    fun createBook(request: LivreRequest): LivreResponse {

        if (request.titre.isBlank()) {
            throw ApiException("Title is required", HttpStatus.BAD_REQUEST)
        }

        if (request.isbn.isBlank()) {
            throw ApiException("ISBN is required", HttpStatus.BAD_REQUEST)
        }

        if (request.anneePublication <= 0) {
            throw ApiException("Invalid publication year", HttpStatus.BAD_REQUEST)
        }

        if (livreRepository.existsByIsbn(request.isbn)) {
            throw ApiException("ISBN already exists", HttpStatus.CONFLICT)
        }

        val auteur = auteurRepository.findByIdOrNull(request.auteurId)
            ?: throw ApiException("Author not found", HttpStatus.NOT_FOUND)

        val categories = categorieRepository.findAllById(request.categorieIds)

        if (categories.size != request.categorieIds.distinct().size) {
            throw ApiException("One or more categories not found", HttpStatus.NOT_FOUND)
        }

        val livre = Livre(
            titre = request.titre,
            isbn = request.isbn,
            anneePublication = request.anneePublication,
            auteur = auteur,
            categories = categories.toMutableSet()
        )

        val savedBook = livreRepository.save(livre)

        return toLivreResponse(savedBook)
    }

    @Transactional
    fun updateBook(id: Int, request: LivreRequest): LivreResponse {
        val livre = livreRepository.findByIdOrNull(id)
            ?: throw ApiException("Book not found", HttpStatus.NOT_FOUND)

        val categories = categorieRepository.findAllById(request.categorieIds)

        if (categories.size != request.categorieIds.distinct().size) {
            throw ApiException("One or more categories not found", HttpStatus.NOT_FOUND)
        }

        if (request.titre.isBlank() || request.isbn.isBlank()) {
            throw ApiException("Invalid book information", HttpStatus.BAD_REQUEST)
        }

        if (livreRepository.existsByIsbn(request.isbn) && livre.isbn != request.isbn) {
            throw ApiException("ISBN already exists", HttpStatus.CONFLICT)
        }

        if (request.anneePublication <= 0) {
            throw ApiException("Invalid publication year", HttpStatus.BAD_REQUEST)
        }

        val auteur = auteurRepository.findByIdOrNull(request.auteurId)
            ?: throw ApiException("Author not found", HttpStatus.NOT_FOUND)

        livre.titre = request.titre
        livre.isbn = request.isbn
        livre.anneePublication = request.anneePublication
        livre.auteur = auteur

        livre.categories.clear()
        livre.categories.addAll(categories)

        val updatedLivre = livreRepository.save(livre)

        return toLivreResponse(updatedLivre)
    }
}