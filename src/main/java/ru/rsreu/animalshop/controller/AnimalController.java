package ru.rsreu.animalshop.controller;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import ru.rsreu.animalshop.model.AnimalForm;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/animals")
public class AnimalController {

    private static List<AnimalForm> animalForms = new ArrayList<>();

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("animalForm", new AnimalForm());
        return "add-animal";
    }

    @PostMapping("/add")
    public String addAnimal(@Valid AnimalForm animalForm, BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "add-animal";
        }

        animalForms.add(animalForm);
        return "redirect:/";
    }

    public static List<AnimalForm> getAnimals() {
        return AnimalController.animalForms;
    }
}
