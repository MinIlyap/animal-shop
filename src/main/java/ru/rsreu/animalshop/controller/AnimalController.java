package ru.rsreu.animalshop.controller;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import ru.rsreu.animalshop.model.Animal;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/animals")
public class AnimalController {

    private static List<Animal> animals = new ArrayList<>();

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("animal", new Animal());
        return "add-animal";
    }

    @PostMapping("/add")
    public String addAnimal(@Valid Animal animal, BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "add-animal";
        }

        animals.add(animal);
        return "redirect:/";
    }

    public static List<Animal> getAnimals() {
        return AnimalController.animals;
    }
}
