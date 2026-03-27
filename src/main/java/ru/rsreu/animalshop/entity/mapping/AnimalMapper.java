package ru.rsreu.animalshop.entity.mapping;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;
import ru.rsreu.animalshop.entity.Animal;
import ru.rsreu.animalshop.entity.dto.AnimalForm;
import ru.rsreu.animalshop.entity.dto.AnimalResponse;
import ru.rsreu.animalshop.repository.BreedRepository;

@Component
@AllArgsConstructor
public class AnimalMapper {
    private final BreedRepository repository;

    public Animal fromDTO(AnimalForm animalDTO) {
        return new Animal(
                animalDTO.getName(),
                animalDTO.getAge(),
                animalDTO.getPrice(),
                repository.findById(animalDTO.getBreedId())
                        .orElseThrow(() -> new IllegalArgumentException("Неверная категория"))
        );
    }

    public AnimalResponse toResponse(Animal animal) {
        return new AnimalResponse(
                animal.getId(),
                animal.getName(),
                animal.getAge(),
                animal.getPrice(),
                animal.getBreed().getName(),
                animal.getBreed().getCategory().getName()
        );
    }
}
