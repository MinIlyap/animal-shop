package ru.rsreu.animalshop.controller.rest;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.rsreu.animalshop.entity.Animal;
import ru.rsreu.animalshop.entity.dto.AnimalForm;
import ru.rsreu.animalshop.entity.dto.AnimalResponse;
import ru.rsreu.animalshop.entity.mapping.AnimalMapper;
import ru.rsreu.animalshop.repository.AnimalRepository;
import ru.rsreu.animalshop.repository.BreedRepository;

import java.util.List;

@RestController
@RequestMapping("/api/animals")
@AllArgsConstructor
public class AnimalRestController {
    private final AnimalRepository animalRepository;
    private final AnimalMapper animalMapper;
    private final BreedRepository breedRepository;

    @GetMapping
    public ResponseEntity<List<AnimalResponse>> getAllAnimals() {
        List<Animal> animals = animalRepository.findAll();
        List<AnimalResponse> response = animals.stream()
                .map(animalMapper::toResponse)
                .toList();

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AnimalResponse> getAnimalById(@PathVariable Long id) {
        Animal animal = animalRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Animal not found with id: " + id));

        return ResponseEntity.ok(animalMapper.toResponse(animal));
    }

    @PostMapping
    public ResponseEntity<AnimalResponse> createAnimal(@RequestBody AnimalForm animal) {
        Animal saved = animalRepository.save(animalMapper.fromForm(animal, breedRepository));

        return ResponseEntity.status(HttpStatus.CREATED).body(animalMapper.toResponse(saved));
    }

    @PutMapping("/{id}")
    @Transactional
    public ResponseEntity<AnimalResponse> updateAnimal(@PathVariable Long id, @RequestBody AnimalForm animalDetails) {
        Animal animal = animalRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Animal not found with id: " + id));

        animal.setName(animalDetails.getName());
        animal.setAge(animalDetails.getAge());
        animal.setPrice(animalDetails.getPrice());
        animal.setBreed(breedRepository.findById(animalDetails.getBreedId())
                .orElseThrow(() -> new RuntimeException("Нет такой породы")));

        return ResponseEntity.ok(animalMapper.toResponse(animal));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAnimal(@PathVariable Long id) {
        Animal animal = animalRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Animal not found with id: " + id));
        animalRepository.delete(animal);

        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}