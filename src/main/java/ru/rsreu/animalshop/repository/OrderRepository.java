package ru.rsreu.animalshop.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.rsreu.animalshop.entity.Order;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
}
