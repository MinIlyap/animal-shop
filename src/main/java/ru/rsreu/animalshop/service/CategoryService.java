package ru.rsreu.animalshop.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.rsreu.animalshop.entity.Category;
import ru.rsreu.animalshop.entity.dto.CategoryForm;
import ru.rsreu.animalshop.entity.dto.CategoryResponse;
import ru.rsreu.animalshop.entity.mapping.CategoryMapper;
import ru.rsreu.animalshop.repository.CategoryRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {
    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    public Category getCategory(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Данной категории не существует!"));
    }

    public CategoryResponse getCategoryResponse(Long id) {
        Category category = getCategory(id);

        return categoryMapper.toResponse(category);
    }

    public List<Category> getAllCategories() {
        return categoryRepository.findAllByOrderByIdAsc();
    }

    public List<CategoryResponse> getAllCategoriesResponses() {
        List<Category> categories = getAllCategories();

        return categories.stream()
                .map(categoryMapper::toResponse)
                .toList();
    }

    @Transactional
    public CategoryResponse saveCategory(CategoryForm categoryForm) {
        Category category = categoryMapper.fromForm(categoryForm);

        Category saved = categoryRepository.save(category);

        return categoryMapper.toResponse(saved);
    }

    public CategoryForm getCategoryEditForm(Long id) {
        Category category = getCategory(id);

        return categoryMapper.toDTO(category);
    }

    @Transactional
    public CategoryResponse updateCategory(Long id, CategoryForm categoryForm) {
        Category category = getCategory(id);

        category.setName(categoryForm.getName());
        category.setDescription(categoryForm.getDescription());

        return categoryMapper.toResponse(category);
    }

    @Transactional
    public void deleteCategory(Long id) {
        categoryRepository.deleteById(id);
    }
}
