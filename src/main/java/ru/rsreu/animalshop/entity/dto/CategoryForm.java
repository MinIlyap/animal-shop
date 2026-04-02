package ru.rsreu.animalshop.entity.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class CategoryForm {
    @NotBlank(message = "Название категории не должно быть пустым")
    private String name;

    @NotBlank(message = "Описание категории должно быть указано")
    private String description;
}
