package me.bpxdevjr.library.entities

import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.JoinTable
import jakarta.persistence.ManyToMany
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table

@Entity
@Table(name = "livre")
class Livre(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Int? = null,

    var titre: String,

    var isbn: String,

    var anneePublication: Int,

    @ManyToOne
    @JoinColumn(name = "auteur_id", nullable = false)
    var auteur: Auteur,

    @ManyToMany
    @JoinTable(
        name = "livre_categorie",
        joinColumns = [JoinColumn(name = "livre_id")],
        inverseJoinColumns = [JoinColumn(name = "categorie_id")]
    )
    var categories: MutableSet<Categorie> = mutableSetOf()
)