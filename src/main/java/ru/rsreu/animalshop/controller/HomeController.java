package ru.rsreu.animalshop.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import ru.rsreu.animalshop.model.AnimalForm;

import java.util.List;

@Controller
@RequestMapping
public class HomeController {

    @GetMapping
    public String home(Model model) {
        List<AnimalForm> animalForms = AnimalController.getAnimals();

        if (animalForms.isEmpty()) {
            animalForms.add(new AnimalForm("Снежок", "Кот", 15000));
            animalForms.add(new AnimalForm("Кеша", "Попугай", 8000));
            animalForms.add(new AnimalForm("Рио", "Ящерица", 12000));
            animalForms.add(new AnimalForm("Джек", "Собака", 25000));
        }

        model.addAttribute("animals", animalForms);

        return "home";
    }
}
