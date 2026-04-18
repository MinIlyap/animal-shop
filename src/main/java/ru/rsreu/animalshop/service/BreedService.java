package ru.rsreu.animalshop.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.rsreu.animalshop.entity.Breed;
import ru.rsreu.animalshop.entity.Category;
import ru.rsreu.animalshop.entity.dto.BreedForm;
import ru.rsreu.animalshop.entity.dto.BreedResponse;
import ru.rsreu.animalshop.entity.mapping.BreedMapper;
import ru.rsreu.animalshop.repository.BreedRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BreedService {
    private final BreedRepository breedRepository;
    private final CategoryService categoryService;
    private final BreedMapper breedMapper;

    public Breed getBreed(Long id) {
        return breedRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Данной породы не существует!"));
    }

    public BreedResponse getBreedResponse(Long id) {
        Breed breed = getBreed(id);

        return breedMapper.toResponse(breed);
    }

    public List<Breed> getAllBreeds() {
        return breedRepository.findAllByOrderByIdAsc();
    }

    public List<BreedResponse> getAllBreedsResponses() {
        List<Breed> breeds = getAllBreeds();

        return breeds.stream()
                .map(breedMapper::toResponse)
                .toList();
    }

    @Transactional
    public BreedResponse saveBreed(BreedForm breedForm) {
        Category category = categoryService.getCategory(breedForm.getCategoryId());
        Breed breed = breedMapper.fromForm(breedForm, category);

        Breed saved = breedRepository.save(breed);

        return breedMapper.toResponse(saved);
    }

    public BreedForm getBreedEditForm(Long id) {
        Breed breed = getBreed(id);

        return breedMapper.toForm(breed);
    }

    @Transactional
    public BreedResponse updateBreed(Long id, BreedForm breedForm) {
        Breed breed = getBreed(id);

        breed.setName(breedForm.getName());
        breed.setCategory(categoryService.getCategory(breedForm.getCategoryId()));

        return breedMapper.toResponse(breed);
    }

    @Transactional
    public void deleteBreed(Long id) {
        breedRepository.deleteById(id);
    }
}
