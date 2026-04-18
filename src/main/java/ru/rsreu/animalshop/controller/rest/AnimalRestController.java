package ru.rsreu.animalshop.controller.rest;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.rsreu.animalshop.entity.dto.AnimalForm;
import ru.rsreu.animalshop.entity.dto.AnimalResponse;
import ru.rsreu.animalshop.service.AnimalService;

import java.util.List;

@RestController
@RequestMapping("/api/animals")
@RequiredArgsConstructor
public class AnimalRestController {
    private final AnimalService animalService;

    @GetMapping
    public ResponseEntity<List<AnimalResponse>> getAllAnimals() {
        return ResponseEntity.ok(animalService.getAllAnimalsResponses());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AnimalResponse> getAnimalById(@PathVariable Long id) {
        AnimalResponse animalResponse;

        try {
            animalResponse = animalService.getAnimalResponse(id);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(animalResponse);
    }

    @PostMapping
    public ResponseEntity<AnimalResponse> createAnimal(@RequestBody AnimalForm animal) {
        return ResponseEntity.status(HttpStatus.CREATED).body(animalService.saveAnimal(animal));
    }

    @PutMapping("/{id}")
    @Transactional
    public ResponseEntity<AnimalResponse> updateAnimal(@PathVariable Long id, @RequestBody AnimalForm animalDetails) {
        AnimalResponse animalResponse;

        try {
            animalResponse = animalService.updateAnimal(id, animalDetails);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(animalResponse);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAnimal(@PathVariable Long id) {
        animalService.deleteAnimal(id);

        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}