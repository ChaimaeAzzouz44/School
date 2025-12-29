package org.example.school.repositories;

import org.example.school.entities.Cours;
import org.example.school.entities.Filiere;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FiliereRepository extends JpaRepository<Filiere, Integer> {

    @EntityGraph(attributePaths = {"eleves", "cours"})
    Optional<Filiere> findWithElevesAndCoursById(Integer id);

    //Explication de cette methode : on utilise @EntityGraph pour
    // charger une filière avec ses élèves et ses cours en une seule requête.
    //Cela nous permet d’éviter les problèmes de Lazy Loading dans Thymeleaf et
    // d’améliorer les performances.
}
