package ru.rsreu.animalshop.controller.rest;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.rsreu.animalshop.entity.dto.BreedForm;
import ru.rsreu.animalshop.entity.dto.BreedResponse;
import ru.rsreu.animalshop.service.BreedService;

import java.util.List;

@RestController
@RequestMapping("/api/breeds")
@RequiredArgsConstructor
public class BreedRestController {
    private final BreedService breedService;

    @GetMapping
    public List<BreedResponse> getAllBreeds() {
        return breedService.getAllBreedsResponses();
    }

    @GetMapping("/{id}")
    public ResponseEntity<BreedResponse> getBreedById(@PathVariable Long id) {
        BreedResponse breedResponse;

        try {
            breedResponse = breedService.getBreedResponse(id);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(breedResponse);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BreedResponse createBreed(@Valid @RequestBody BreedForm form) {
        return breedService.saveBreed(form);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BreedResponse> updateBreed(@PathVariable Long id,
                                                     @Valid @RequestBody BreedForm form) {
        BreedResponse breedResponse;

        try {
            breedResponse = breedService.updateBreed(id, form);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(breedResponse);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteBreed(@PathVariable Long id) {
        breedService.deleteBreed(id);
    }
}