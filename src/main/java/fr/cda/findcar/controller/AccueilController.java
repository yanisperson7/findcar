package fr.cda.findcar.controller;

import fr.cda.findcar.repository.AnnonceRepository;
import fr.cda.findcar.repository.MarqueRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Page d'accueil du site.
 */
@Controller
public class AccueilController {

    private final AnnonceRepository annonceRepository;
    private final MarqueRepository marqueRepository;

    public AccueilController(AnnonceRepository annonceRepository, MarqueRepository marqueRepository) {
        this.annonceRepository = annonceRepository;
        this.marqueRepository = marqueRepository;
    }

    /**
     * Affiche la page d'accueil : formulaire de recherche et dernières voitures ajoutées.
     *
     * @param model les données transmises à la page
     * @return la page templates/accueil.html
     */
    @GetMapping("/")
    public String afficherAccueil(Model model) {
        model.addAttribute("marques", marqueRepository.findAll());
        model.addAttribute("dernieres", annonceRepository.findTop3ByOrderByIdDesc());
        return "accueil";
    }
}