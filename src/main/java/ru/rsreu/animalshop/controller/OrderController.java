package ru.rsreu.animalshop.controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import ru.rsreu.animalshop.entity.Animal;
import ru.rsreu.animalshop.entity.Order;
import ru.rsreu.animalshop.entity.dto.OrderForm;
import ru.rsreu.animalshop.repository.AnimalRepository;
import ru.rsreu.animalshop.repository.OrderRepository;

import java.time.LocalDateTime;

@Controller
@RequestMapping("/order")
@AllArgsConstructor
public class OrderController {
    private final OrderRepository orderRepo;
    private final AnimalRepository animalRepo;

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

        Animal animal = animalRepo.findById(orderForm.getAnimalId())
                .orElseThrow(() -> new IllegalArgumentException("Неверное животное"));

        Order order = new Order();
        order.setCustomerName(orderForm.getCustomerName());
        order.setEmail(orderForm.getEmail());
        order.setQuantity(orderForm.getQuantity());
        order.setOrderDate(LocalDateTime.now());
        order.setAnimalId(animal.getId());

        orderRepo.save(order);
        return "redirect:/order/success";
    }

    @GetMapping("/success")
    public String orderSuccess() {
        return "order-success";
    }
}
