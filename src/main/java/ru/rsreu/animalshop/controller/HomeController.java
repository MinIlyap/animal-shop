package ru.rsreu.animalshop.controller;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import ru.rsreu.animalshop.config.AppProperties;
import ru.rsreu.animalshop.entity.Animal;
import ru.rsreu.animalshop.repository.AnimalRepository;

import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping
@AllArgsConstructor
public class HomeController {
    private final AnimalRepository animalRepository;
    private final AppProperties appProperties;

    @GetMapping
    public String home(Model model) {
        int limit = appProperties.getShop().getMaxAnimalsPerPage();

        List<Animal> animals = animalRepository.findAll().stream()
                .limit(limit)
                .toList();

        model.addAttribute("animals", animals);
        return "home";
    }
}
