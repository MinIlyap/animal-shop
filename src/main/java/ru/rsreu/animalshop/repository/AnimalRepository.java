package ru.rsreu.animalshop.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.rsreu.animalshop.entity.Animal;

@Repository
public interface AnimalRepository extends JpaRepository<Animal, Long> {
}
