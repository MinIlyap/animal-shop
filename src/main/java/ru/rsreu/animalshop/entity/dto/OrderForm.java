package ru.rsreu.animalshop.entity.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class OrderForm {
    @NotBlank(message = "Имя покупателя не должно быть пустым")
    private String customerName;

    @NotBlank(message = "Email обязателен")
    @Email(message = "Некорректный формат email")
    private String email;

    @NotNull(message = "Животное должно быть выбрано")
    private String animalId;

    @NotNull(message = "Количество должно быть указано")
    @Min(value = 1, message = "Количество должно быть не меньше 1")
    @Digits(integer = 3, fraction = 0, message = "Количество должно быть целым числом")
    private Integer quantity;
}
