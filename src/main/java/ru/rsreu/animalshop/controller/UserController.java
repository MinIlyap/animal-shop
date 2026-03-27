package ru.rsreu.animalshop.controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import ru.rsreu.animalshop.entity.Gender;
import ru.rsreu.animalshop.entity.User;
import ru.rsreu.animalshop.entity.dto.UserRegistrationDTO;
import ru.rsreu.animalshop.repository.OrderRepository;
import ru.rsreu.animalshop.repository.UserRepository;
import ru.rsreu.animalshop.service.UserService;

@Controller
@AllArgsConstructor
public class UserController {

    private final UserService userService;
    private final UserRepository userRepo;
    private final OrderRepository orderRepo;

    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        model.addAttribute("userRegistrationDTO", new UserRegistrationDTO());
        model.addAttribute("genders", Gender.values());
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(@Valid UserRegistrationDTO userRegistrationDTO,
                               BindingResult result,
                               Model model) {
        if (result.hasErrors()) {
            return "register";
        }

        try {
            userService.register(userRegistrationDTO);
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
            return "register";
        }

        return "redirect:/login";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/profile")
    public String profile(Authentication authentication, Model model) {
        String email = authentication.getName();
        User user = userRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Пользователь не найден"));

        model.addAttribute("user", user);
        model.addAttribute("orders", orderRepo.findByUser_Id(user.getId()).orElse(null));

        return "profile";
    }
}
