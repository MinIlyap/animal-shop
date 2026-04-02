package ru.rsreu.animalshop.entity.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BreedResponse {
    private Long id;
    private String name;
    private Long categoryId;
    private String categoryName;
}
