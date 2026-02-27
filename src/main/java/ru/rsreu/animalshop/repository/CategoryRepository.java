package ru.rsreu.animalshop.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.rsreu.animalshop.entity.Category;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
}
