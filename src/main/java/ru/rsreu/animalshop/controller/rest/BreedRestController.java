package ru.rsreu.animalshop.controller.rest;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.rsreu.animalshop.entity.Breed;
import ru.rsreu.animalshop.entity.Category;
import ru.rsreu.animalshop.entity.dto.BreedForm;
import ru.rsreu.animalshop.entity.dto.BreedResponse;
import ru.rsreu.animalshop.entity.mapping.BreedMapper;
import ru.rsreu.animalshop.repository.BreedRepository;
import ru.rsreu.animalshop.repository.CategoryRepository;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/breeds")
@AllArgsConstructor
public class BreedRestController {
    private final BreedRepository breedRepository;
    private final CategoryRepository categoryRepository;
    private final BreedMapper breedMapper;

    @GetMapping
    public List<BreedResponse> getAllBreeds() {
        return breedRepository.findAll().stream()
                .map(breedMapper::toResponse)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BreedResponse> getBreedById(@PathVariable Long id) {
        return breedRepository.findById(id)
                .map(breedMapper::toResponse)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BreedResponse createBreed(@Valid @RequestBody BreedForm form) {
        Category category = categoryRepository.findById(form.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Категория не найдена"));

        Breed breed = new Breed();
        breed.setName(form.getName());
        breed.setCategory(category);
        Breed saved = breedRepository.save(breed);

        return breedMapper.toResponse(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BreedResponse> updateBreed(@PathVariable Long id,
                                                     @Valid @RequestBody BreedForm form) {
        return breedRepository.findById(id)
                .map(breed -> {
                    Category category = categoryRepository.findById(form.getCategoryId())
                            .orElseThrow(() -> new RuntimeException("Категория не найдена"));
                    breed.setName(form.getName());
                    breed.setCategory(category);
                    Breed updated = breedRepository.save(breed);
                    return ResponseEntity.ok(breedMapper.toResponse(updated));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteBreed(@PathVariable Long id) {
        breedRepository.deleteById(id);
    }
}