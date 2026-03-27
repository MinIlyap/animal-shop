package ru.rsreu.animalshop.entity.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.rsreu.animalshop.entity.User;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class OrderForm {
    @NotNull(message = "Животное должно быть выбрано")
    private Long animalId;

    @NotNull(message = "Количество должно быть указано")
    @Min(value = 1, message = "Количество должно быть не меньше 1")
    @Digits(integer = 3, fraction = 0, message = "Количество должно быть целым числом")
    private Integer quantity;
}
