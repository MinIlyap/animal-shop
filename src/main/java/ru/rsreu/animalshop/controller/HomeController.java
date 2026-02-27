package ru.rsreu.animalshop.controller;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import ru.rsreu.animalshop.repository.AnimalRepository;

@Controller
@RequestMapping
@AllArgsConstructor
public class HomeController {
    private final AnimalRepository animalRepository;

    @GetMapping
    public String home(Model model) {
        model.addAttribute("animals", animalRepository.findAll());
        return "home";
    }
}
