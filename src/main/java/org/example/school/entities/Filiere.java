package org.example.school.entities;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "filiere")
public class Filiere {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(unique = true, nullable = false)
    private String code;

    @Column(nullable = false)
    private String nom;

//    @OneToMany(mappedBy = "filiere", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
//    private List<Eleve> eleves = new ArrayList<>();
//
//    @OneToMany(mappedBy = "filiere", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
//    private List<Cours> cours = new ArrayList<>();
    @OneToMany(mappedBy = "filiere", fetch = FetchType.LAZY)
    private Set<Cours> cours = new HashSet<>();

    @OneToMany(mappedBy = "filiere", fetch = FetchType.LAZY)
    private Set<Eleve> eleves = new HashSet<>();

    public Filiere(String code, int id, String nom) {
        this.code = code;
        this.id = id;
        this.nom = nom;
    }
    public Filiere() {}

    public String getCode() {
        return code;
    }

    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public Set<Cours> getCours() {
        return cours;
    }

    public void setCours(Set<Cours> cours) {
        this.cours = cours;
    }

    public Set<Eleve> getEleves() {
        return eleves;
    }

    public void setEleves(Set<Eleve> eleves) {
        this.eleves = eleves;
    }
}
