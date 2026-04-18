package ru.rsreu.animalshop.controller.rest;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.rsreu.animalshop.entity.User;
import ru.rsreu.animalshop.entity.dto.OrderForm;
import ru.rsreu.animalshop.entity.dto.OrderResponse;
import ru.rsreu.animalshop.service.OrderService;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderRestController {
    private final OrderService orderService;

    @GetMapping
    public ResponseEntity<List<OrderResponse>> getOrdersForCurrentUser() {
        User currentUser = orderService.getCurrentUser();

        return ResponseEntity.ok(orderService.getAllOrderResponsesForUser(currentUser));
    }

    @PostMapping
    public ResponseEntity<OrderResponse> createOrder(@RequestBody OrderForm orderForm) {
        return ResponseEntity.status(HttpStatus.CREATED).body(orderService.saveOrder(orderForm));
    }
}