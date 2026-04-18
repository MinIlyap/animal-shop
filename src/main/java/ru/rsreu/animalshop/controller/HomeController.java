package ru.rsreu.animalshop.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import ru.rsreu.animalshop.config.AppProperties;
import ru.rsreu.animalshop.entity.Animal;
import ru.rsreu.animalshop.service.AnimalService;

import java.util.List;

@Controller
@RequestMapping
@RequiredArgsConstructor
public class HomeController {
    private final AnimalService animalService;
    private final AppProperties appProperties;

    @GetMapping
    public String home(Model model) {
        int limit = appProperties.getShop().getMaxAnimalsPerPage();

        List<Animal> animals = animalService.getAllAnimals().stream()
                .limit(limit)
                .toList();

        model.addAttribute("animals", animals);
        return "home";
    }
}
