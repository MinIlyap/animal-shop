package ru.rsreu.animalshop.controller.rest;

import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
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

@RestController
@RequestMapping("/api/orders")
@AllArgsConstructor
public class OrderRestController {
    private final OrderRepository orderRepository;
    private final OrderService orderService;
    private final OrderMapper orderMapper;

    @GetMapping
    public ResponseEntity<Page<OrderResponse>> getOrdersForCurrentUser(Pageable pageable) {
        User currentUser = orderService.getCurrentUser();

        Page<Order> orders = orderRepository.findByUser(currentUser, pageable);
        Page<OrderResponse> response = orders.map(orderMapper::toResponse);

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