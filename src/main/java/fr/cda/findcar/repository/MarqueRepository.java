package fr.cda.findcar.repository;

import fr.cda.findcar.model.Marque;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Accès aux marques.
 */
public interface MarqueRepository extends JpaRepository<Marque, Integer> {
}