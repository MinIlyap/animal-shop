package ru.rsreu.animalshop.model;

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
    @NotBlank(message = "Имя не должно быть пустым")
    private String name;

    @NotBlank(message = "Вид животного не должен быть пустым!")
    private String species;

    @NotBlank(message = "Цена не должна быть пустой")
    @Min(value = 0, message = "Цена не может быть отрицательной")
    @Digits(integer = 6, fraction = 2, message = "Цена должна быть числом с двумя десятичными знаками")
    private double price;
}

