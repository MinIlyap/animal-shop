package ru.rsreu.animalshop.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import ru.rsreu.animalshop.entity.dto.BreedForm;
import ru.rsreu.animalshop.service.BreedService;
import ru.rsreu.animalshop.service.CategoryService;

@Controller
@RequestMapping("/admin/breeds")
@RequiredArgsConstructor
public class BreedController {
    private final BreedService breedService;
    private final CategoryService categoryService;

    @GetMapping
    public String listBreeds(Model model) {
        model.addAttribute("breeds", breedService.getAllBreeds());

        return "breeds";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("breedForm", new BreedForm());
        model.addAttribute("categories", categoryService.getAllCategories());
        model.addAttribute("actionUrl", "/admin/breeds/add");

        return "breed-form";
    }

    @PostMapping("/add")
    public String addBreed(@Valid BreedForm breedForm,
                           BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("breeds", breedService.getAllBreeds());
            return "breed-form";
        }

        breedService.saveBreed(breedForm);

        return "redirect:/admin/breeds";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        model.addAttribute("breedForm", breedService.getBreedEditForm(id));
        model.addAttribute("categories", categoryService.getAllCategories());
        model.addAttribute("actionUrl", "/admin/breeds/edit/" + id);

        return "breed-form";
    }

    @PostMapping("/edit/{id}")
    public String updateBreed(@PathVariable Long id, @Valid BreedForm breedForm,
                              BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("breeds", breedService.getAllBreeds());
            return "breed-form";
        }

        breedService.updateBreed(id, breedForm);

        return "redirect:/admin/breeds";
    }

    @GetMapping("/delete/{id}")
    public String deleteBreed(@PathVariable Long id) {
        breedService.deleteBreed(id);

        return "redirect:/admin/breeds";
    }
}