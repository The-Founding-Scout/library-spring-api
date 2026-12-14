package me.bpxdevjr.library.repositories

import me.bpxdevjr.library.entities.Auteur
import org.springframework.data.jpa.repository.JpaRepository

interface AuteurRepository: JpaRepository<Auteur, Int>