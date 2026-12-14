package me.bpxdevjr.library.controllers

import me.bpxdevjr.library.dto.emprunt.EmpruntRequest
import me.bpxdevjr.library.dto.emprunt.EmpruntResponse
import me.bpxdevjr.library.services.EmpruntService
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController


@RestController
@RequestMapping("/api/emprunts")
class EmpruntController (private val empruntService: EmpruntService) {

    @PostMapping
    fun createEmprunt(@RequestBody request: EmpruntRequest): EmpruntResponse {
        return empruntService.createEmprunt(request)
    }

    @GetMapping
    fun getEmprunts(): List<EmpruntResponse> {
        return empruntService.getEmprunts()
    }

    @GetMapping("/{id}")
    fun getEmprunt(@PathVariable id: Int): EmpruntResponse {
        return empruntService.getEmpruntById(id)
    }

    @PutMapping("/{id}")
    fun updateEmprunt(@PathVariable id: Int): EmpruntResponse {
        return empruntService.returnEmprunt(id)
    }

    @DeleteMapping("/{id}")
    fun deleteEmprunt(@PathVariable id: Int) {
        empruntService.deleteEmpruntById(id)
    }
}