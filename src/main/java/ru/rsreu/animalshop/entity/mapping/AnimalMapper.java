package ru.rsreu.animalshop.entity.mapping;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;
import ru.rsreu.animalshop.entity.Animal;
import ru.rsreu.animalshop.entity.dto.AnimalForm;
import ru.rsreu.animalshop.repository.BreedRepository;

@AllArgsConstructor
@Component
public class AnimalMapper {

    private final BreedRepository repository;

    public Animal fromDTO(AnimalForm animalDTO) {
        Animal animal = new Animal();

        animal.setName(animalDTO.getName());
        animal.setAge(animalDTO.getAge());
        animal.setBreed(repository.findById(animalDTO.getBreedId())
                .orElseThrow(() -> new IllegalArgumentException("Неверная категория")));
        animal.setPrice(animalDTO.getPrice());

        return animal;
    }
}
