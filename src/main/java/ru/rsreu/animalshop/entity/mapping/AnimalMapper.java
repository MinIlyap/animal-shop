package ru.rsreu.animalshop.entity.mapping;

import org.mapstruct.*;
import ru.rsreu.animalshop.entity.Animal;
import ru.rsreu.animalshop.entity.dto.AnimalForm;
import ru.rsreu.animalshop.entity.dto.AnimalResponse;
import ru.rsreu.animalshop.repository.BreedRepository;

@Mapper(componentModel = "spring")
public interface AnimalMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "breed", ignore = true)
    Animal fromForm(AnimalForm animalForm, @Context BreedRepository repository);

    @AfterMapping
    default void enrichWithBreedData(AnimalForm animalForm,
                                     @MappingTarget Animal animal,
                                     @Context BreedRepository repository) {
        animal.setBreed(repository.findById(animalForm.getBreedId())
                .orElseThrow(() -> new IllegalArgumentException("Неправильная категория")));
    }

    @Mapping(target = "breedId", expression = "java(animal.getBreed().getId())")
    AnimalForm toForm(Animal animal);

    @Mapping(target = "breedName", expression = "java(animal.getBreed().getName())")
    @Mapping(target = "categoryName", expression = "java(animal.getBreed().getCategory().getName())")
    AnimalResponse toResponse(Animal animal);
}
