package fr.cda.findcar.repository;

import fr.cda.findcar.model.Annonce;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * Accès aux annonces de la base de données.
 */
public interface AnnonceRepository extends JpaRepository<Annonce, Integer> {

    /**
     * @return les 3 dernières annonces ajoutées
     */
    List<Annonce> findTop3ByOrderByIdDesc();
}