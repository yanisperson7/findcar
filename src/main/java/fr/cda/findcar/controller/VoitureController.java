package fr.cda.findcar.controller;

import fr.cda.findcar.model.Annonce;
import fr.cda.findcar.repository.AnnonceRepository;
import fr.cda.findcar.repository.MarqueRepository;
import fr.cda.findcar.service.AnnonceService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * Page "Nos voitures" : recherche et liste des annonces.
 */
@Controller
public class VoitureController {

    private final AnnonceService annonceService;
    private final MarqueRepository marqueRepository;
    private final AnnonceRepository annonceRepository;

    public VoitureController(AnnonceService annonceService, MarqueRepository marqueRepository, AnnonceRepository annonceRepository) {
        this.annonceService = annonceService;
        this.marqueRepository = marqueRepository;
        this.annonceRepository = annonceRepository;
    }

    /**
     * Affiche les annonces correspondant aux critères de recherche.
     * Sans critère, toutes les annonces sont affichées.
     *
     * @param marque la marque choisie dans le formulaire
     * @param modele le modèle saisi
     * @param ville  la ville saisie
     * @param model  les données transmises à la page
     * @return la page templates/voitures.html
     */
    @GetMapping("/voitures")
    public String listerVoitures(@RequestParam(defaultValue = "") String marque,
                                 @RequestParam(defaultValue = "") String modele,
                                 @RequestParam(defaultValue = "") String ville,
                                 Model model) {
        model.addAttribute("annonces", annonceService.rechercher(marque, modele, ville));
        model.addAttribute("marques", marqueRepository.findAll());

        // On renvoie aussi les critères, pour que le formulaire reste rempli après la recherche
        model.addAttribute("marque", marque);
        model.addAttribute("modele", modele);
        model.addAttribute("ville", ville);
        return "voitures";
    }

    /**
     * Affiche le détail d'une annonce.
     *
     * @param id    le numéro de l'annonce
     * @param model les données transmises à la page
     * @return la page details.html
     */
    @GetMapping("/voitures/{id}")
    public String afficherDetails(@PathVariable Integer id, Model model) {
        Annonce annonce = annonceRepository.findById(id).orElse(null);

        // Aucune annonce avec ce numéro : on retourne à la liste
        if (annonce == null) {
            return "redirect:/voitures";
        }

        model.addAttribute("annonce", annonce);
        return "details";
    }
}