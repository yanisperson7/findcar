package fr.cda.findcar.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

/**
 * Une annonce de voiture enregistrée par l'application.
 */
@Entity
@Table(name = "annonce")
public class Annonce {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private Integer prix;
    private Integer kms;
    private Integer annee;
    private String lieu;

    @Column(name = "url_photo")
    private String urlPhoto;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "url_annonce")
    private String urlAnnonce;

    @Column(name = "date_ajout")
    private LocalDateTime dateAjout;

    // Les 4 liens vers les autres tables
    @ManyToOne
    @JoinColumn(name = "id_modele")
    private Modele modele;

    @ManyToOne
    @JoinColumn(name = "id_energie")
    private Energie energie;

    @ManyToOne
    @JoinColumn(name = "id_transmission")
    private Transmission transmission;

    @ManyToOne
    @JoinColumn(name = "id_site")
    private Site site;

    public Integer getId() {
        return id;
    }

    public Integer getPrix() {
        return prix;
    }

    public Integer getKms() {
        return kms;
    }

    public Integer getAnnee() {
        return annee;
    }

    public String getLieu() {
        return lieu;
    }

    public String getUrlPhoto() {
        return urlPhoto;
    }

    public String getDescription() {
        return description;
    }

    public String getUrlAnnonce() {
        return urlAnnonce;
    }

    public LocalDateTime getDateAjout() {
        return dateAjout;
    }

    public Modele getModele() {
        return modele;
    }

    public Energie getEnergie() {
        return energie;
    }

    public Transmission getTransmission() {
        return transmission;
    }

    public Site getSite() {
        return site;
    }
}