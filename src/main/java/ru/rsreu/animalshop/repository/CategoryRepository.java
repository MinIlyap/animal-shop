package ru.rsreu.animalshop.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import ru.rsreu.animalshop.entity.Category;

@Repository
public interface CategoryRepository extends MongoRepository<Category, String> {
}
