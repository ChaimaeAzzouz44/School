package org.example.school.services;

import org.example.school.entities.Cours;
import org.example.school.entities.Filiere;
import org.example.school.repositories.CoursRepository;
import org.example.school.repositories.FiliereRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CoursService {
    @Autowired
    private CoursRepository coursRepository;
    @Autowired
    private FiliereRepository filiereRepository;

//    public void createCours(Cours cours) {
//        coursRepository.save(cours);
//    }
    public Cours createCours(Cours cours, Integer filiereId) {

        Filiere filiere = filiereRepository.findById(filiereId)
                .orElseThrow(() -> new IllegalArgumentException("Filiere introuvable : id=" + filiereId));
        cours.setFiliere(filiere);
        return coursRepository.save(cours);
    }
    public Cours updateCours(Cours cours, Integer filiereId) {
        Cours existing = coursRepository.findById(cours.getId())
                .orElseThrow(() -> new IllegalArgumentException("Cours introuvable : id=" + cours.getId()));

        existing.setCode(cours.getCode());
        existing.setIntitule(cours.getIntitule());
        Filiere filiere = filiereRepository.findById(filiereId)
                .orElseThrow(() -> new IllegalArgumentException("Filiere introuvable : id=" + filiereId));
        existing.setFiliere(filiere);
        return coursRepository.save(existing);
    }

    public void deleteCours(Integer id) {
        coursRepository.deleteById(id);
    }
    public List<Cours> getAllCours() {
        return coursRepository.findAll();
    }
    public Cours getCoursById(Integer id) {
        return coursRepository.findById(id).get();
    }
}
