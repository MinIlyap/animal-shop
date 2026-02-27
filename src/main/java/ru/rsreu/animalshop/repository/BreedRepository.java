package ru.rsreu.animalshop.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import ru.rsreu.animalshop.entity.Breed;

import java.util.List;

@Repository
public interface BreedRepository extends MongoRepository<Breed, String> {
    List<Breed> findByCategoryId(String categoryId);
}
