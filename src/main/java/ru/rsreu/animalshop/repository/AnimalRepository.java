package ru.rsreu.animalshop.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import ru.rsreu.animalshop.entity.Animal;

@Repository
public interface AnimalRepository extends MongoRepository<Animal, String> {
}
