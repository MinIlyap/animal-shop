package ru.rsreu.animalshop.controller;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import ru.rsreu.animalshop.entity.Category;
import ru.rsreu.animalshop.entity.dto.CategoryForm;
import ru.rsreu.animalshop.service.CategoryService;

@Controller
@RequestMapping("/admin/categories")
@RequiredArgsConstructor
public class CategoryController {
    private final CategoryService categoryService;

    @GetMapping
    public String listCategories(Model model) {
        model.addAttribute("categories", categoryService.getAllCategories());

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
            model.addAttribute("categories", categoryService.getAllCategories());
            return "category-form";
        }

        categoryService.saveCategory(categoryForm);

        return "redirect:/admin/categories";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Category category = categoryService.getCategory(id);

        model.addAttribute("categoryForm", categoryService.getCategoryEditForm(id));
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
            model.addAttribute("categories", categoryService.getAllCategories());
            return "category-form";
        }

        categoryService.updateCategory(id, categoryForm);

        return "redirect:/admin/categories";
    }

    @GetMapping("/delete/{id}")
    public String deleteCategory(@PathVariable Long id) {
        categoryService.deleteCategory(id);

        return "redirect:/admin/categories";
    }
}