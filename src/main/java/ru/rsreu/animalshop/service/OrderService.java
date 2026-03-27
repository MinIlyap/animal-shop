package ru.rsreu.animalshop.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import ru.rsreu.animalshop.entity.Order;
import ru.rsreu.animalshop.entity.dto.OrderForm;
import ru.rsreu.animalshop.entity.mapping.OrderMapper;
import ru.rsreu.animalshop.repository.OrderRepository;

@Service
@AllArgsConstructor
public class OrderService {

    private final OrderMapper orderMapper;
    private final OrderRepository repository;

    public void processOrder(OrderForm orderForm) {
        Order processingOrder = orderMapper.fromDTO(orderForm);

        double totalPrice = processingOrder.getAnimal().getPrice()
                            *
                            processingOrder.getQuantity();

        processingOrder.setTotalPrice(totalPrice);
        repository.save(processingOrder);
    }
}
