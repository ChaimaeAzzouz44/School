package org.example.school.services;

import org.example.school.entities.Cours;
import org.example.school.entities.DossierAdministratif;
import org.example.school.entities.Eleve;
import org.example.school.entities.Filiere;
import org.example.school.repositories.CoursRepository;
import org.example.school.repositories.EleveRepository;
import org.example.school.repositories.FiliereRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.Year;
import java.util.List;

@Service
public class EleveService {
    @Autowired
    private EleveRepository eleveRepository;
    @Autowired
    private FiliereRepository filiereRepository;
    @Autowired
    private CoursRepository coursRepository;

//    public void createEleve(Eleve eleve) {
//        eleveRepository.save(eleve);
//    }

    //affectation filière + inscription aux cours + création dossier administratif + génération du numéro
    public Eleve createEleve(Eleve eleve, Integer filiereId, List<Integer> coursIds) {

        // affecter eleve a une filiere
        Filiere filiere = filiereRepository.findById(filiereId)
                .orElseThrow(() -> new IllegalArgumentException("Filiere introuvable : id=" + filiereId));
        eleve.setFiliere(filiere);

        // inscription aux cours
        if (coursIds != null && !coursIds.isEmpty()) {
            List<Cours> coursList = coursRepository.findAllById(coursIds);
            eleve.setCours(coursList);
        }

        // creation automatique du dossier administratif
        DossierAdministratif dossier = new DossierAdministratif();
        dossier.setDateCreation(LocalDate.now());
        String annee = String.valueOf(Year.now().getValue());
        dossier.setNumeroInscription("TEMP-" + filiere.getCode() + "-" + annee);
        eleve.setDossierAdministratif(dossier);
        Eleve saved = eleveRepository.save(eleve);
        String numeroFinal = filiere.getCode() + "-" + annee + "-" + saved.getId();
        saved.getDossierAdministratif().setNumeroInscription(numeroFinal);
        return eleveRepository.save(saved);

    }

    public Eleve updateEleve(Eleve eleve, Integer filiereId, List<Integer> coursIds) {

        Eleve existing = eleveRepository.findById(eleve.getId())
                .orElseThrow(() -> new IllegalArgumentException("Eleve introuvable : id=" + eleve.getId()));

        Filiere filiere = filiereRepository.findById(filiereId)
                .orElseThrow(() -> new IllegalArgumentException("Filiere introuvable : id=" + filiereId));

        existing.setNom(eleve.getNom());
        existing.setPrenom(eleve.getPrenom());
        existing.setFiliere(filiere);
        if (coursIds != null && !coursIds.isEmpty()) {
            existing.setCours(coursRepository.findAllById(coursIds));
        } else {
            existing.setCours(List.of());
        }

        if (existing.getDossierAdministratif() == null) {
            DossierAdministratif dossier = new DossierAdministratif();
            dossier.setDateCreation(LocalDate.now());
            String annee = String.valueOf(Year.now().getValue());
            String numeroFinal = filiere.getCode() + "-" + annee + "-" + existing.getId();
            dossier.setNumeroInscription(numeroFinal);
            existing.setDossierAdministratif(dossier);
        }
        return eleveRepository.save(existing);
    }
    public void deleteEleve(Integer id) {
        eleveRepository.deleteById(id);
    }
    public List<Eleve> getAllEleves() {
        return eleveRepository.findAll();
    }
    public Eleve getEleveById(int id) {
        return eleveRepository.findById(id).get();
    }
}
