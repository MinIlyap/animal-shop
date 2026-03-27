package ru.rsreu.animalshop.controller.rest;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.rsreu.animalshop.entity.Order;
import ru.rsreu.animalshop.entity.User;
import ru.rsreu.animalshop.entity.dto.OrderForm;
import ru.rsreu.animalshop.entity.dto.OrderResponse;
import ru.rsreu.animalshop.entity.mapping.OrderMapper;
import ru.rsreu.animalshop.repository.OrderRepository;
import ru.rsreu.animalshop.service.OrderService;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/orders")
@AllArgsConstructor
public class OrderRestController {
    private final OrderRepository orderRepository;
    private final OrderService orderService;
    private final OrderMapper orderMapper;

    @GetMapping
    public ResponseEntity<List<OrderResponse>> getOrdersForCurrentUser() {
        User currentUser = orderService.getCurrentUser();

        List<Order> orders = orderRepository.findByUser(currentUser);
        List<OrderResponse> response = orders.stream()
                .map(orderMapper::toResponse)
                .collect(Collectors.toList());

        return ResponseEntity.ok(response);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<OrderResponse> createOrder(@RequestBody OrderForm orderForm) {
        Order order = orderService.processOrder(orderForm);
        OrderResponse response = orderMapper.toResponse(order);

        return ResponseEntity.ok(response);
    }
}