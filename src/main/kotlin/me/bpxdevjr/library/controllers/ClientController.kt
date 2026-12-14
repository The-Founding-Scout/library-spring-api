package me.bpxdevjr.library.controllers

import me.bpxdevjr.library.dto.client.ClientRequest
import me.bpxdevjr.library.dto.client.ClientResponse
import me.bpxdevjr.library.services.ClientService
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController


@RestController
@RequestMapping("/api/clients")
class ClientController(private val clientService: ClientService) {

    @PostMapping
    fun createClient(@RequestBody request: ClientRequest): ClientResponse = clientService.createClient(request)

    @GetMapping
    fun getClients(): List<ClientResponse> = clientService.getClients()

    @GetMapping("/{id}")
    fun getClientById(@PathVariable id: Int): ClientResponse = clientService.getClientById(id)

    @PutMapping("/{id}")
    fun updateClient(@PathVariable id: Int, @RequestBody request: ClientRequest): ClientResponse =
        clientService.updateClient(id, request)

    @DeleteMapping("/{id}")
    fun deleteClient(@PathVariable id: Int) = clientService.deleteClientById(id)
}