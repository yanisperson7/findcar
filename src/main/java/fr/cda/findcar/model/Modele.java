package fr.cda.findcar.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

/**
 * Un modèle de voiture, qui appartient à une marque.
 */
@Entity
@Table(name = "modele")
public class Modele {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String nom;

    // Plusieurs modèles pour une marque : la colonne id_marque pointe vers la table marque
    @ManyToOne
    @JoinColumn(name = "id_marque")
    private Marque marque;

    public Integer getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public Marque getMarque() {
        return marque;
    }
}