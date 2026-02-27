package ru.rsreu.animalshop.controller;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import ru.rsreu.animalshop.entity.Animal;
import ru.rsreu.animalshop.entity.Breed;
import ru.rsreu.animalshop.entity.Category;
import ru.rsreu.animalshop.entity.dto.AnimalView;
import ru.rsreu.animalshop.repository.AnimalRepository;
import ru.rsreu.animalshop.repository.BreedRepository;
import ru.rsreu.animalshop.repository.CategoryRepository;

import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping
@AllArgsConstructor
public class HomeController {
    private final AnimalRepository animalRepository;
    private final BreedRepository breedRepo;
    private final CategoryRepository categoryRepo;

    @GetMapping
    public String home(Model model) {
        List<Animal> animals = animalRepository.findAll();

        List<AnimalView> animalViews = animals.stream()
                        .map(animal -> {
                            Breed breed = breedRepo.findById(animal.getBreedId()).orElse(null);
                            String breedName = breed != null ? breed.getName() : "неизвестно";
                            String categoryName = "неизвестно";
                            if (breed != null) {
                                Category category = categoryRepo.findById(breed.getCategoryId()).orElse(null);
                                categoryName = category != null ? category.getName() : "неизвестно";
                            }
                            return new AnimalView(animal.getId(), animal.getName(), animal.getAge(),
                                    breedName, categoryName, animal.getPrice());
                        }).collect(Collectors.toList());

        model.addAttribute("animals", animalViews);
        return "home";
    }
}
