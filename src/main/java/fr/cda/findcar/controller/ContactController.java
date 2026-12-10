package fr.cda.findcar.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

/**
 * Pages contact.
 */
@Controller
public class ContactController {

    /**
     * Affiche la page Contact.
     *
     * @return la page templates/contact.html
     */
    @GetMapping("/contact")
    public String afficherContact() {
        return "contact";
    }

    /**
     * Reçoit le formulaire de contact. les données ne sont pas envoyées : on affiche seulement un message de confirmation.
     *
     * @param model les données transmises à la page
     * @return la page templates/contact.html
     */
    @PostMapping("/contact")
    public String envoyerMessage(Model model) {
        model.addAttribute("message", "Merci, votre message a bien été envoyé. Nous vous répondrons sous 24 heures.");
        return "contact";
    }
}
