package ru.rsreu.animalshop.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import ru.rsreu.animalshop.entity.Order;

@Repository
public interface OrderRepository extends MongoRepository<Order, String> {
}
