package me.bpxdevjr.library.services

import me.bpxdevjr.library.dto.categorie.CategorieRequest
import me.bpxdevjr.library.dto.categorie.CategorieResponse
import me.bpxdevjr.library.entities.Categorie
import me.bpxdevjr.library.exceptions.ApiException
import me.bpxdevjr.library.repositories.CategorieRepository
import me.bpxdevjr.library.repositories.LivreRepository
import org.springframework.data.repository.findByIdOrNull
import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service


@Service
class CategorieService(
    private val categorieRepository: CategorieRepository,
    private val livreRepository: LivreRepository
) {

    private fun toCategorieResponse(categorie: Categorie): CategorieResponse {
        return CategorieResponse(
            id = categorie.id ?: throw Exception("Category has no ID"),
            nom = categorie.nom,
            description = categorie.description,
        )
    }

    fun getCategories(): List<CategorieResponse> {
        return categorieRepository.findAll().map { categorie -> toCategorieResponse(categorie) }
    }

    fun getCategorieById(id: Int): CategorieResponse {
        val categorie =
            categorieRepository.findByIdOrNull(id) ?: throw ApiException("Categorie not found", HttpStatus.NOT_FOUND)

        return toCategorieResponse(categorie)
    }

    fun deleteCategorieById(id: Int) {
        val categorie =
            categorieRepository.findByIdOrNull(id)
                ?: throw ApiException("Categorie not found", HttpStatus.NOT_FOUND)

        val categorieId = categorie.id
            ?: throw Exception("Category has no ID")

        if (livreRepository.existsByCategoriesId(categorieId)) {
            throw ApiException(
                "Cannot delete a category associated with books",
                HttpStatus.CONFLICT
            )
        }

        categorieRepository.deleteById(categorieId)
    }

    fun createCategorie(request: CategorieRequest): CategorieResponse {

        if (request.nom.isBlank()) {
            throw ApiException("Nom cannot be blank", HttpStatus.BAD_REQUEST)
        }

        val categorie = Categorie(
            nom = request.nom,
            description = request.description,
        )

        val savedCategorie = categorieRepository.save(categorie)

        return toCategorieResponse(savedCategorie)
    }

    fun updateCategorie(id: Int, request: CategorieRequest): CategorieResponse {
        var categorie = categorieRepository.findByIdOrNull(id) ?: throw ApiException("Categorie not found", HttpStatus.NOT_FOUND)

        if (request.nom.isBlank()) {
            throw ApiException("Nom cannot be blank", HttpStatus.BAD_REQUEST)
        }

        categorie.nom = request.nom
        categorie.description = request.description

        val savedCategorie = categorieRepository.save(categorie)

        return toCategorieResponse(savedCategorie)
    }
}