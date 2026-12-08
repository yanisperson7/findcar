package fr.cda.findcar.repository;

import fr.cda.findcar.model.Annonce;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Accès aux annonces de la base de données.
 */
public interface AnnonceRepository extends JpaRepository<Annonce, Integer> {
}