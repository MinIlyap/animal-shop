package ru.rsreu.animalshop.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.rsreu.animalshop.entity.Animal;
import ru.rsreu.animalshop.entity.Breed;
import ru.rsreu.animalshop.entity.dto.AnimalForm;
import ru.rsreu.animalshop.entity.dto.AnimalResponse;
import ru.rsreu.animalshop.entity.mapping.AnimalMapper;
import ru.rsreu.animalshop.repository.AnimalRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AnimalService {
    private final AnimalRepository animalRepository;
    private final BreedService breedService;
    private final AnimalMapper animalMapper;

    public List<Animal> getAllAnimals() {
        return animalRepository.findAllByOrderByIdAsc();
    }

    public List<AnimalResponse> getAllAnimalsResponses() {
        List<Animal> animals = getAllAnimals();

        return animals.stream()
                .map(animalMapper::toResponse)
                .toList();
    }

    @Transactional
    public AnimalResponse saveAnimal(AnimalForm animalForm) {
        Breed breed = breedService.getBreed(animalForm.getBreedId());

        Animal animal = animalMapper.fromForm(animalForm, breed);
        Animal saved = animalRepository.save(animal);

        return animalMapper.toResponse(saved);
    }

    public Animal getAnimal(Long id) {
        return animalRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Животное не найдено"));
    }

    public AnimalResponse getAnimalResponse(Long id) {
        Animal animal = getAnimal(id);

        return animalMapper.toResponse(animal);
    }

    public AnimalForm getEditFormForAnimal(Long id) {
        Animal animal = getAnimal(id);

        return animalMapper.toForm(animal);
    }

    @Transactional
    public AnimalResponse updateAnimal(Long id, AnimalForm animalForm) {
        Animal animal = getAnimal(id);
        Breed breed = breedService.getBreed(animalForm.getBreedId());

        animal.setName(animalForm.getName());
        animal.setAge(animalForm.getAge());
        animal.setPrice(animalForm.getPrice());
        animal.setBreed(breed);

        return animalMapper.toResponse(animal);
    }

    @Transactional
    public void deleteAnimal(Long id) {
        animalRepository.deleteById(id);
    }
}
