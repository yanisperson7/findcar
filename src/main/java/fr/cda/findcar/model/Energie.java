package fr.cda.findcar.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Un type d'énergie.
 */
@Entity
@Table(name = "energie")          // ← nom de la table
public class Energie {            // ← nom de la classe

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String libelle;       // ← "libelle" au lieu de "nom"

    public Integer getId() {
        return id;
    }

    public String getLibelle() {
        return libelle;
    }
}