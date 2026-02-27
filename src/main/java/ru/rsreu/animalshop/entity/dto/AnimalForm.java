package ru.rsreu.animalshop.entity.dto;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AnimalForm {
    @NotBlank(message = "Имя не может быть пустым")
    private String name;

    @NotNull(message = "Возраст должен быть указан")
    @Min(value = 0, message = "Возраст не может быть отрицательным")
    @Digits(integer = 3, fraction = 0, message = "Возраст должен быть целым числом")
    private Integer age;

    @NotNull(message = "Порода должна быть выбрана")
    private String breedId;

    @NotNull(message = "Цена должна быть указана")
    @Min(value = 0, message = "Цена не может быть отрицательной")
    @Digits(integer = 10, fraction = 2, message = "Цена должна быть числом с двумя десятичными знаками")
    private Double price;
}
