package me.bpxdevjr.library.repositories

import me.bpxdevjr.library.entities.Categorie
import org.springframework.data.jpa.repository.JpaRepository

interface CategorieRepository: JpaRepository<Categorie, Int>