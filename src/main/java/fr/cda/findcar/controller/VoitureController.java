package fr.cda.findcar.controller;

import fr.cda.findcar.repository.AnnonceRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Pages "Nos voitures" : liste des annonces.
 */
@Controller
public class VoitureController {

    private final AnnonceRepository annonceRepository;

    public VoitureController(AnnonceRepository annonceRepository) {
        this.annonceRepository = annonceRepository;
    }

    /**
     * Affiche la liste de toutes les annonces.
     *
     * @param model les données transmises à la page
     * @return le nom de la page
     */
    @GetMapping("/voitures")
    public String listerVoitures(Model model) {
        model.addAttribute("annonces", annonceRepository.findAll());
        return "voitures";
    }
}