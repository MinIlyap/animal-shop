package ru.rsreu.animalshop.controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import ru.rsreu.animalshop.entity.Animal;
import ru.rsreu.animalshop.entity.dto.AnimalForm;
import ru.rsreu.animalshop.entity.mapping.AnimalMapper;
import ru.rsreu.animalshop.repository.AnimalRepository;
import ru.rsreu.animalshop.repository.BreedRepository;

@Controller
@RequestMapping("/admin/animals")
@AllArgsConstructor
public class AnimalController {
    private final AnimalRepository animalRepository;
    private final BreedRepository breedRepository;
    private final AnimalMapper animalMapper;

    @GetMapping
    public String listAnimals(Model model) {
        model.addAttribute("animals", animalRepository.findAllByOrderByIdAsc());

        return "animals";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("animalForm", new AnimalForm());
        model.addAttribute("breeds", breedRepository.findAllByOrderByIdAsc());
        model.addAttribute("actionUrl", "/admin/animals/add");

        return "animal-form";
    }

    @PostMapping("/add")
    public String addAnimal(@Valid AnimalForm animalForm,
                            BindingResult result,
                            Model model) {
        if (result.hasErrors()) {
            model.addAttribute("breeds", breedRepository.findAllByOrderByIdAsc());
            return "animal-form";
        }

        Animal animal = animalMapper.fromForm(animalForm, breedRepository);
        animalRepository.save(animal);

        return "redirect:/admin/animals";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Animal animal = animalRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Животное не найдено"));

        AnimalForm animalForm = animalMapper.toForm(animal);
        model.addAttribute("animalForm", animalForm);
        model.addAttribute("breeds", breedRepository.findAllByOrderByIdAsc());
        model.addAttribute("actionUrl", "/admin/animals/edit/" + id);

        return "animal-form";
    }

    @PostMapping("/edit/{id}")
    public String updateAnimal(@PathVariable Long id,
                               @Valid @ModelAttribute("animalForm") AnimalForm animalForm,
                               BindingResult result,
                               Model model) {
        if (result.hasErrors()) {
            model.addAttribute("breeds", breedRepository.findAllByOrderByIdAsc());
            model.addAttribute("actionUrl", "/admin/animals/edit/" + id);
            return "animal-form";
        }

        Animal animal = animalRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Животное не найдено: " + id));
        animal.setName(animalForm.getName());
        animal.setAge(animalForm.getAge());
        animal.setPrice(animalForm.getPrice());
        animal.setBreed(breedRepository.findById(animalForm.getBreedId())
                .orElseThrow(() -> new IllegalArgumentException("Порода не найдена")));

        animalRepository.save(animal);

        return "redirect:/admin/animals";
    }

    @PostMapping("/delete/{id}")
    public String deleteAnimal(@PathVariable Long id) {
        animalRepository.deleteById(id);

        return "redirect:/admin/animals";
    }
}
