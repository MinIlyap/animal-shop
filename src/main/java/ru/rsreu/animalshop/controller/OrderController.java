package ru.rsreu.animalshop.controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import ru.rsreu.animalshop.entity.dto.OrderForm;
import ru.rsreu.animalshop.repository.AnimalRepository;
import ru.rsreu.animalshop.service.OrderService;

@Controller
@RequestMapping("/order")
@AllArgsConstructor
public class OrderController {
    private final AnimalRepository animalRepo;
    private final OrderService orderService;

    @GetMapping
    public String showOrderForm(Model model) {
        model.addAttribute("orderForm", new OrderForm());
        model.addAttribute("animals", animalRepo.findAll());
        return "order-form";
    }

    @PostMapping
    public String submitOrder(@Valid OrderForm orderForm, BindingResult result, Model model) {
        if(result.hasErrors()) {
            model.addAttribute("animals", animalRepo.findAll());
            return "order-form";
        }

        orderService.processOrder(orderForm);

        return "redirect:/order/success";
    }

    @GetMapping("/success")
    public String orderSuccess() {
        return "order-success";
    }
}
