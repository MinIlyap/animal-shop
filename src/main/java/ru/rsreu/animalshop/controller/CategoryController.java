package ru.rsreu.animalshop.controller;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import ru.rsreu.animalshop.entity.Category;
import ru.rsreu.animalshop.entity.dto.CategoryForm;
import ru.rsreu.animalshop.entity.mapping.CategoryMapper;
import ru.rsreu.animalshop.repository.CategoryRepository;

@Controller
@RequestMapping("/admin/categories")
@AllArgsConstructor
public class CategoryController {
    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    @GetMapping
    public String listCategories(Model model) {
        model.addAttribute("categories", categoryRepository.findAllByOrderByIdAsc());

        return "categories";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("categoryForm", new CategoryForm());
        model.addAttribute("actionUrl", "/admin/categories/add");

        return "category-form";
    }

    @PostMapping("/add")
    public String addCategory(@Valid CategoryForm categoryForm,
                              BindingResult result,
                              Model model) {
        if (result.hasErrors()) {
            model.addAttribute("categories", categoryRepository.findAllByOrderByIdAsc());
            return "category-form";
        }

        categoryRepository.save(categoryMapper.fromForm(categoryForm));

        return "redirect:/admin/categories";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid category id: " + id));

        model.addAttribute("categoryForm", categoryMapper.toDTO(category));
        model.addAttribute("actionUrl", category.getId() == null ?
                "/admin/categories/add" : "/admin/categories/edit/" + category.getId());

        return "category-form";
    }

    @PostMapping("/edit/{id}")
    @Transactional
    public String updateCategory(@PathVariable Long id,
                                 @Valid CategoryForm categoryForm,
                                 BindingResult result,
                                 Model model) {
        if (result.hasErrors()) {
            model.addAttribute("categories", categoryRepository.findAllByOrderByIdAsc());
            return "category-form";
        }

        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid category id"));
        category.setName(categoryForm.getName());
        category.setDescription(categoryForm.getDescription());

        return "redirect:/admin/categories";
    }

    @GetMapping("/delete/{id}")
    public String deleteCategory(@PathVariable Long id) {
        categoryRepository.deleteById(id);;

        return "redirect:/admin/categories";
    }
}