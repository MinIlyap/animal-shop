package ru.rsreu.animalshop.controller.rest;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.rsreu.animalshop.entity.Category;
import ru.rsreu.animalshop.entity.dto.CategoryForm;
import ru.rsreu.animalshop.entity.dto.CategoryResponse;
import ru.rsreu.animalshop.entity.mapping.CategoryMapper;
import ru.rsreu.animalshop.repository.CategoryRepository;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/categories")
@AllArgsConstructor
public class CategoryRestController {
    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    @GetMapping
    public List<CategoryResponse> getAllCategories() {
        return categoryRepository.findAll().stream()
                .map(categoryMapper::toResponse)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoryResponse> getCategoryById(@PathVariable Long id) {
        return categoryRepository.findById(id)
                .map(categoryMapper::toResponse)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CategoryResponse createCategory(@Valid @RequestBody CategoryForm form) {
        Category category = new Category();
        category.setName(form.getName());
        category.setDescription(form.getDescription());
        Category saved = categoryRepository.save(category);

        return categoryMapper.toResponse(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CategoryResponse> updateCategory(@PathVariable Long id,
                                                           @Valid @RequestBody CategoryForm form) {
        return categoryRepository.findById(id)
                .map(category -> {
                    category.setName(form.getName());
                    category.setDescription(form.getDescription());
                    Category updated = categoryRepository.save(category);
                    return ResponseEntity.ok(categoryMapper.toResponse(updated));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCategory(@PathVariable Long id) {
        categoryRepository.deleteById(id);
    }
}