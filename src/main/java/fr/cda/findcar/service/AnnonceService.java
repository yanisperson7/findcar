package fr.cda.findcar.service;

import fr.cda.findcar.model.Annonce;
import fr.cda.findcar.repository.AnnonceRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * Recherche des annonces selon les critères saisis par l'utilisateur.
 */
@Service
public class AnnonceService {

    private final AnnonceRepository annonceRepository;

    public AnnonceService(AnnonceRepository annonceRepository) {
        this.annonceRepository = annonceRepository;
    }

    /**
     * Renvoie les annonces qui correspondent aux critères.
     * Un critère vide n'est pas pris en compte.
     *
     * @param marque la marque choisie (ou vide)
     * @param modele le modèle saisi (ou vide)
     * @param ville  la ville saisie (ou vide)
     * @return les annonces correspondantes
     */
    public List<Annonce> rechercher(String marque, String modele, String ville) {
        List<Annonce> resultats = new ArrayList<>();

        modele = modele.toLowerCase();
        ville = ville.toLowerCase();

        for (Annonce annonce : annonceRepository.findAll()) {

            String marqueAnnonce = annonce.getModele().getMarque().getNom();
            String modeleAnnonce = annonce.getModele().getNom().toLowerCase();
            String villeAnnonce = annonce.getLieu().toLowerCase();

            // Au départ, on garde l'annonce
            boolean garder = true;

            // Filtre sur la marque
            if (!marque.isEmpty()) {
                if (!marqueAnnonce.equals(marque)) {
                    garder = false;
                }
            }

            // Filtre sur le modèle
            if (!modele.isEmpty()) {
                if (!modeleAnnonce.contains(modele)) {
                    garder = false;
                }
            }

            // Filtre sur la ville
            if (!ville.isEmpty()) {
                if (!villeAnnonce.contains(ville)) {
                    garder = false;
                }
            }

            // Si aucun filtre ne l'a éliminée, on l'ajoute aux résultats
            if (garder) {
                resultats.add(annonce);
            }
        }
        return resultats;
    }
}