package ru.rsreu.animalshop.entity.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class BreedForm {
    @NotBlank(message = "Название породы не должно быть пустым")
    private String name;

    @NotNull(message = "Категория должна быть указана")
    private Long categoryId;
}
