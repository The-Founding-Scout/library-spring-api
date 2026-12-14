package me.bpxdevjr.library.repositories

import me.bpxdevjr.library.entities.Client
import org.springframework.data.jpa.repository.JpaRepository

interface ClientRepository: JpaRepository<Client, Int> {
    fun existsByEmail(email: String): Boolean
}