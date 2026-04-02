package ru.rsreu.animalshop.entity.mapping;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ru.rsreu.animalshop.entity.Category;
import ru.rsreu.animalshop.entity.dto.CategoryForm;
import ru.rsreu.animalshop.entity.dto.CategoryResponse;

@Mapper(componentModel = "spring")
public interface CategoryMapper {

    @Mapping(target = "id", ignore = true)
    Category fromForm(CategoryForm form);

    CategoryForm toDTO(Category category);

    CategoryResponse toResponse(Category category);
}
