package ru.rsreu.animalshop.controller;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import ru.rsreu.animalshop.entity.Breed;
import ru.rsreu.animalshop.entity.dto.BreedForm;
import ru.rsreu.animalshop.entity.mapping.BreedMapper;
import ru.rsreu.animalshop.repository.BreedRepository;
import ru.rsreu.animalshop.repository.CategoryRepository;

@Controller
@RequestMapping("/admin/breeds")
@AllArgsConstructor
public class BreedController {
    private final BreedRepository breedRepository;
    private final CategoryRepository categoryRepository;
    private final BreedMapper breedMapper;

    @GetMapping
    public String listBreeds(Model model) {
        model.addAttribute("breeds", breedRepository.findAllByOrderByIdAsc());

        return "breeds";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("breedForm", new BreedForm());
        model.addAttribute("categories", categoryRepository.findAllByOrderByIdAsc());
        model.addAttribute("actionUrl", "/admin/breeds/add");

        return "breed-form";
    }

    @PostMapping("/add")
    public String addBreed(@Valid BreedForm breedForm,
                           BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("breeds", breedRepository.findAllByOrderByIdAsc());
            return "breed-form";
        }

        Breed breed = breedMapper.fromForm(breedForm, categoryRepository);

        breedRepository.save(breed);

        return "redirect:/admin/breeds";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Breed breed = breedRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid breed id: " + id));

        model.addAttribute("breedForm", breedMapper.toForm(breed));
        model.addAttribute("categories", categoryRepository.findAllByOrderByIdAsc());
        model.addAttribute("actionUrl", "/admin/breeds/edit/" + id);

        return "breed-form";
    }

    @PostMapping("/edit/{id}")
    @Transactional
    public String updateBreed(@PathVariable Long id, @Valid BreedForm breedForm,
                              BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("breeds", breedRepository.findAllByOrderByIdAsc());
            return "breed-form";
        }

        Breed breed = breedRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid breed id: " + id));
        breed.setName(breedForm.getName());
        breed.setCategory(categoryRepository.findById(breedForm.getCategoryId()).
                orElseThrow(() -> new RuntimeException("Категория не найдена")));

        return "redirect:/admin/breeds";
    }

    @GetMapping("/delete/{id}")
    public String deleteBreed(@PathVariable Long id) {
        breedRepository.deleteById(id);

        return "redirect:/admin/breeds";
    }
}