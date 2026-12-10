package fr.cda.findcar.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Page À propos.
 */
@Controller
public class AProposController {

    /**
     * Affiche la page À propos.
     *
     * @return la page templates/apropos.html
     */
    @GetMapping("/a-propos")
    public String afficherAPropos() {
        return "apropos";
    }
}