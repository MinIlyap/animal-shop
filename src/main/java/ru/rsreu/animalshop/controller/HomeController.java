package ru.rsreu.animalshop.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import ru.rsreu.animalshop.model.Animal;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;

@Controller
@RequestMapping
public class HomeController {

    @GetMapping
    public String home(Model model) {
        List<Animal> animals = Arrays.asList(
                new Animal("Снежок", "Кот", 15000),
                new Animal("Кеша", "Попугай", 8000),
                new Animal("Рио", "Ящерица", 12000),
                new Animal("Джек", "Собака", 25000)
        );

        model.addAttribute("animals", animals);

        return "home";
    }
}
