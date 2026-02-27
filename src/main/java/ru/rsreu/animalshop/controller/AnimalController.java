package ru.rsreu.animalshop.controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import ru.rsreu.animalshop.entity.Animal;
import ru.rsreu.animalshop.entity.Breed;
import ru.rsreu.animalshop.entity.Category;
import ru.rsreu.animalshop.entity.dto.AnimalForm;
import ru.rsreu.animalshop.repository.AnimalRepository;
import ru.rsreu.animalshop.repository.BreedRepository;

@Controller
@RequestMapping("/animals")
@AllArgsConstructor
public class AnimalController {
    private final AnimalRepository animalRepo;
    private final BreedRepository breedRepo;

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("animalForm", new AnimalForm());
        model.addAttribute("breeds", breedRepo.findAll());
        return "add-animal";
    }

    @PostMapping("/add")
    public String addAnimal(@Valid AnimalForm animalForm, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("breeds", breedRepo.findAll());
            return "add-animal";
        }

        Breed breed = breedRepo.findById(animalForm.getBreedId())
                .orElseThrow(() -> new IllegalArgumentException("Неверная категория"));

        Animal animalEntity = new Animal();
        animalEntity.setName(animalForm.getName());
        animalEntity.setAge(animalForm.getAge());
        animalEntity.setPrice(animalForm.getPrice());
        animalEntity.setBreed(breed);

        animalRepo.save(animalEntity);
        return "redirect:/";
    }
}
