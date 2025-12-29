package org.example.school.services;

import org.example.school.entities.Cours;
import org.example.school.entities.Filiere;
import org.example.school.repositories.FiliereRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FiliereService {
    @Autowired
    private FiliereRepository filiereRepository;

    public void createFiliere(Filiere filiere) {
        filiereRepository.save(filiere);
    }
    public void updateFiliere(Filiere filiere) {
        filiereRepository.save(filiere);
    }
    public void deleteFiliere(Integer id) {
        filiereRepository.deleteById(id);
    }
    public List<Filiere> getAllFilieres() {
        return filiereRepository.findAll();
    }
    public Filiere getFiliereById(Integer id) {
        return filiereRepository.findById(id).get();
    }

    public Filiere getFiliereWithElevesAndCours(Integer id) {
        return filiereRepository
                .findWithElevesAndCoursById(id)
                .orElseThrow(() -> new RuntimeException("Filiere introuvable"));
    }
}
