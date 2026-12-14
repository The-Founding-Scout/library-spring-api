package me.bpxdevjr.library.entities

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import java.time.LocalDate

@Entity
@Table(name = "emprunt")
class Emprunt(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Int? = null,

    @ManyToOne
    @JoinColumn(name = "client_id", nullable = false)
    var client: Client,

    @ManyToOne
    @JoinColumn(name = "livre_id", nullable = false)
    var livre: Livre,

    var dateEmprunt: LocalDate,

    @Column(name = "date_retour_prevue")
    var dateEcheance: LocalDate,

    var dateRetour: LocalDate? = null
)
