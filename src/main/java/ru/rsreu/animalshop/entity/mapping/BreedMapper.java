package ru.rsreu.animalshop.entity.mapping;

import org.mapstruct.*;
import ru.rsreu.animalshop.entity.Breed;
import ru.rsreu.animalshop.entity.Category;
import ru.rsreu.animalshop.entity.dto.BreedForm;
import ru.rsreu.animalshop.entity.dto.BreedResponse;

@Mapper(componentModel = "spring")
public interface BreedMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "name", expression = "java(breedForm.getName())")
    Breed fromForm(BreedForm breedForm, Category category);

    BreedForm toForm(Breed breed);

    @Mapping(target = "categoryId", expression = "java(breed.getCategory().getId())")
    @Mapping(target = "categoryName", expression = "java(breed.getCategory().getName())")
    BreedResponse toResponse(Breed breed);
}
