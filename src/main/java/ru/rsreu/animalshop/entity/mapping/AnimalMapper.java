package ru.rsreu.animalshop.entity.mapping;

import org.mapstruct.*;
import ru.rsreu.animalshop.entity.Animal;
import ru.rsreu.animalshop.entity.Breed;
import ru.rsreu.animalshop.entity.dto.AnimalForm;
import ru.rsreu.animalshop.entity.dto.AnimalResponse;

@Mapper(componentModel = "spring")
public interface AnimalMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "name", expression = "java(animalForm.getName())")
    Animal fromForm(AnimalForm animalForm, Breed breed);

    @Mapping(target = "breedId", expression = "java(animal.getBreed().getId())")
    AnimalForm toForm(Animal animal);

    @Mapping(target = "breedName", expression = "java(animal.getBreed().getName())")
    @Mapping(target = "categoryName", expression = "java(animal.getBreed().getCategory().getName())")
    AnimalResponse toResponse(Animal animal);
}
