package ru.rsreu.animalshop.entity.mapping;

import org.mapstruct.*;
import ru.rsreu.animalshop.entity.Breed;
import ru.rsreu.animalshop.entity.dto.BreedForm;
import ru.rsreu.animalshop.repository.CategoryRepository;

@Mapper(componentModel = "spring")
public interface BreedMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "category", ignore = true)
    Breed fromForm(BreedForm breedForm, @Context CategoryRepository repository);

    @AfterMapping
    default void enrichWithCategoryData(BreedForm breedForm,
                                        @MappingTarget Breed breed,
                                        @Context CategoryRepository repository) {
        breed.setCategory(repository.findById(breedForm.getCategoryId())
                .orElseThrow(() -> new IllegalArgumentException("Неправильная категория")));
    }

    BreedForm toForm(Breed breed);
}
