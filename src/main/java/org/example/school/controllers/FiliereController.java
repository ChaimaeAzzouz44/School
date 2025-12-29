package org.example.school.controllers;

import org.example.school.entities.Filiere;
import org.example.school.services.FiliereService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/filieres")
public class FiliereController {

    @Autowired
    private FiliereService filiereService;

    @GetMapping
    public String listFilieres(Model model) {
        model.addAttribute("filieres", filiereService.getAllFilieres());
        return "filieres/list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("filiere", new Filiere());
        return "filieres/form";
    }

    @PostMapping("/save")
    public String saveFiliere(@ModelAttribute Filiere filiere) {
        if (filiere.getId() == 0) {
            filiereService.createFiliere(filiere);
        } else {
            filiereService.updateFiliere(filiere);
        }
        return "redirect:/filieres";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Integer id, Model model) {
        model.addAttribute("filiere", filiereService.getFiliereById(id));
        return "filieres/form";
    }

    @GetMapping("/delete/{id}")
    public String deleteFiliere(@PathVariable Integer id) {
        filiereService.deleteFiliere(id);
        return "redirect:/filieres";
    }

    @GetMapping("/details/{id}")
    public String showDetails(@PathVariable Integer id, Model model) {
        model.addAttribute("filiere", filiereService.getFiliereWithElevesAndCours(id));
        return "filieres/details";
    }
}