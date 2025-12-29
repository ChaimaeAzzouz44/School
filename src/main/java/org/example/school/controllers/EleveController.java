package org.example.school.controllers;

import org.example.school.entities.Eleve;
import org.example.school.services.CoursService;
import org.example.school.services.EleveService;
import org.example.school.services.FiliereService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/eleves")
public class EleveController {

    @Autowired
    private EleveService eleveService;

    @Autowired
    private FiliereService filiereService;

    @Autowired
    private CoursService coursService;

    @GetMapping
    public String listEleves(Model model) {
        model.addAttribute("eleves", eleveService.getAllEleves());
        return "eleves/list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("eleve", new Eleve());
        model.addAttribute("filieres", filiereService.getAllFilieres());
        model.addAttribute("coursList", coursService.getAllCours());
        return "eleves/form";
    }

    @PostMapping("/save")
    public String saveEleve(@ModelAttribute Eleve eleve,
                            @RequestParam Integer filiereId,
                            @RequestParam(required = false) List<Integer> coursIds) {

        if (eleve.getId() == 0) {
            eleveService.createEleve(eleve, filiereId, coursIds);
        } else {
            eleveService.updateEleve(eleve, filiereId, coursIds);
        }

        return "redirect:/eleves";
    }



    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Integer id, Model model) {
        model.addAttribute("eleve", eleveService.getEleveById(id));
        model.addAttribute("filieres", filiereService.getAllFilieres());
        model.addAttribute("coursList", coursService.getAllCours());
        return "eleves/form";
    }

    @GetMapping("/delete/{id}")
    public String deleteEleve(@PathVariable Integer id) {
        eleveService.deleteEleve(id);
        return "redirect:/eleves";
    }

    @GetMapping("/details/{id}")
    public String showDetails(@PathVariable Integer id, Model model) {
        model.addAttribute("eleve", eleveService.getEleveById(id));
        return "eleves/details";
    }
}