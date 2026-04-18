package ru.rsreu.animalshop.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import ru.rsreu.animalshop.entity.dto.AnimalForm;
import ru.rsreu.animalshop.service.AnimalService;
import ru.rsreu.animalshop.service.BreedService;

@Controller
@RequestMapping("/admin/animals")
@RequiredArgsConstructor
public class AnimalController {
    private final AnimalService animalService;
    private final BreedService breedService;

    @GetMapping
    public String listAnimals(Model model) {
        model.addAttribute("animals", animalService.getAllAnimals());

        return "animals";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("animalForm", new AnimalForm());
        model.addAttribute("breeds", breedService.getAllBreeds());
        model.addAttribute("actionUrl", "/admin/animals/add");

        return "animal-form";
    }

    @PostMapping("/add")
    public String addAnimal(@Valid AnimalForm animalForm,
                            BindingResult result,
                            Model model) {
        if (result.hasErrors()) {
            model.addAttribute("breeds", breedService.getAllBreeds());
            return "animal-form";
        }

        animalService.saveAnimal(animalForm);

        return "redirect:/admin/animals";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        AnimalForm animalForm = animalService.getEditFormForAnimal(id);

        model.addAttribute("animalForm", animalForm);
        model.addAttribute("breeds", breedService.getAllBreeds());
        model.addAttribute("actionUrl", "/admin/animals/edit/" + id);

        return "animal-form";
    }

    @PostMapping("/edit/{id}")
    public String updateAnimal(@PathVariable Long id,
                               @Valid @ModelAttribute("animalForm") AnimalForm animalForm,
                               BindingResult result,
                               Model model) {
        if (result.hasErrors()) {
            model.addAttribute("breeds", breedService.getAllBreeds());
            model.addAttribute("actionUrl", "/admin/animals/edit/" + id);
            return "animal-form";
        }

        animalService.updateAnimal(id, animalForm);

        return "redirect:/admin/animals";
    }

    @GetMapping("/delete/{id}")
    public String deleteAnimal(@PathVariable Long id) {
        animalService.deleteAnimal(id);

        return "redirect:/admin/animals";
    }
}
