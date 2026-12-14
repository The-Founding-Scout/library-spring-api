package me.bpxdevjr.library.services

import me.bpxdevjr.library.dto.client.ClientRequest
import me.bpxdevjr.library.dto.client.ClientResponse
import me.bpxdevjr.library.entities.Client
import me.bpxdevjr.library.exceptions.ApiException
import me.bpxdevjr.library.repositories.ClientRepository
import me.bpxdevjr.library.repositories.EmpruntRepository
import org.springframework.data.repository.findByIdOrNull
import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service


@Service
class ClientService (private val clientRepository: ClientRepository, private val empruntRepository: EmpruntRepository) {

    private fun toClientResponse (client: Client): ClientResponse {
        return ClientResponse(
            id = client.id ?: throw ApiException("id can't be null.", HttpStatus.NOT_FOUND),
            nom = client.nom,
            prenom = client.prenom,
            email = client.email,
        )
    }

    fun getClients(): List<ClientResponse> {
        return clientRepository.findAll().map { client -> toClientResponse(client) }
    }

    fun getClientById(id: Int): ClientResponse {
        val client = clientRepository.findByIdOrNull(id) ?: throw ApiException("client not found.", HttpStatus.NOT_FOUND)
        return toClientResponse(client)
    }

    fun deleteClientById(id: Int) {
        val client = clientRepository.findByIdOrNull(id) ?: throw ApiException("client not found.", HttpStatus.NOT_FOUND)

        if (empruntRepository.existsByClientIdAndDateRetourIsNull(id)) {
            throw ApiException(
                "Cannot delete a client with unreturned books",
                HttpStatus.CONFLICT
            )
        }

        clientRepository.delete(client)
    }

    fun createClient(request: ClientRequest): ClientResponse {

        if (request.nom.isBlank()) {
            throw ApiException("Nom cannot be blank.", HttpStatus.BAD_REQUEST)
        }

        if (request.prenom.isBlank()) {
            throw ApiException("Prenom cannot be blank.", HttpStatus.BAD_REQUEST)
        }

        if (!request.email.contains("@")) {
            throw ApiException("Invalid email format.", HttpStatus.BAD_REQUEST)
        }

        if (clientRepository.existsByEmail(request.email)) {
            throw ApiException("Email already exists.", HttpStatus.CONFLICT)
        }

        val client = Client(
            nom = request.nom,
            prenom = request.prenom,
            email = request.email,
        )

        val savedClient = clientRepository.save(client)

        return toClientResponse(savedClient)
    }

    fun updateClient(id: Int, request: ClientRequest): ClientResponse {
        val client = clientRepository.findByIdOrNull(id) ?: throw ApiException("client not found.", HttpStatus.NOT_FOUND)

        if (request.nom.isBlank()) {
            throw ApiException("Nom cannot be blank.", HttpStatus.BAD_REQUEST)
        }

        if (request.prenom.isBlank()) {
            throw ApiException("Prenom cannot be blank.", HttpStatus.BAD_REQUEST)
        }

        if (!request.email.contains("@")) {
            throw ApiException("Invalid email format.", HttpStatus.BAD_REQUEST)
        }

        if (client.email != request.email && clientRepository.existsByEmail(request.email)) {
            throw ApiException("Email already exists.", HttpStatus.CONFLICT)
        }

        client.email = request.email
        client.nom = request.nom
        client.prenom = request.prenom

        val updatedClient = clientRepository.save(client)
        return toClientResponse(updatedClient)
    }

}