package ru.rsreu.animalshop.controller.rest;

import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.rsreu.animalshop.entity.Animal;
import ru.rsreu.animalshop.entity.dto.AnimalResponse;
import ru.rsreu.animalshop.entity.mapping.AnimalMapper;
import ru.rsreu.animalshop.repository.AnimalRepository;

@RestController
@RequestMapping("/api/animals")
@AllArgsConstructor
public class AnimalRestController {
    private final AnimalRepository animalRepository;
    private final AnimalMapper animalMapper;

    @GetMapping
    public ResponseEntity<Page<AnimalResponse>> getAllAnimals(Pageable pageable) {
        Page<Animal> animals = animalRepository.findAll(pageable);
        Page<AnimalResponse> response = animals.map(animalMapper::toResponse);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AnimalResponse> getAnimalById(@PathVariable Long id) {
        Animal animal = animalRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Animal not found with id: " + id));

        return ResponseEntity.ok(animalMapper.toResponse(animal));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AnimalResponse createAnimal(@RequestBody Animal animal) {
        Animal saved = animalRepository.save(animal);

        return animalMapper.toResponse(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AnimalResponse> updateAnimal(@PathVariable Long id, @RequestBody Animal animalDetails) {
        Animal animal = animalRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Animal not found with id: " + id));
        animal.setName(animalDetails.getName());
        animal.setAge(animalDetails.getAge());
        animal.setPrice(animalDetails.getPrice());
        animal.setBreed(animalDetails.getBreed());
        Animal updated = animalRepository.save(animal);
        return ResponseEntity.ok(animalMapper.toResponse(updated));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteAnimal(@PathVariable Long id) {
        Animal animal = animalRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Animal not found with id: " + id));
        animalRepository.delete(animal);
    }
}