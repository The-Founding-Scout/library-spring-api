package me.bpxdevjr.library.controllers

import me.bpxdevjr.library.dto.categorie.CategorieRequest
import me.bpxdevjr.library.dto.categorie.CategorieResponse
import me.bpxdevjr.library.entities.Categorie
import me.bpxdevjr.library.services.CategorieService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController


@RestController
@RequestMapping("/categories")
class CategorieController (private val categorieService: CategorieService) {

    @PostMapping
    fun addCategorie(@RequestBody categorie: CategorieRequest): CategorieResponse = categorieService.createCategorie(categorie)

    @GetMapping
    fun getCategories(): List<CategorieResponse> = categorieService.getCategories()

    @GetMapping("/{id}")
    fun getCategorieById(@PathVariable id: Int): CategorieResponse = categorieService.getCategorieById(id)

    @PutMapping("/{id}")
fun updateCategorie(@PathVariable id: Int, @RequestBody request: CategorieRequest) : CategorieResponse = categorieService.updateCategorie(id, request)

    @DeleteMapping("/{id}")
    fun deleteCategorie(@PathVariable id: Int) = categorieService.deleteCategorieById(id)
}