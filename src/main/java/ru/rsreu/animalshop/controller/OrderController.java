package ru.rsreu.animalshop.controller;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import ru.rsreu.animalshop.model.OrderForm;

@Controller
@RequestMapping("/order")
public class OrderController {

    @GetMapping
    public String showOrderForm(Model model) {
        model.addAttribute("orderForm", new OrderForm());
        return "order-form";
    }

    @PostMapping
    public String submitOrder(@Valid OrderForm orderForm, BindingResult result, Model model) {
        if(result.hasErrors()) {
            return "order-form";
        }

        return "redirect:/order/success";
    }

    @GetMapping("/success")
    public String orderSuccess() {
        return "order-success";
    }
}
