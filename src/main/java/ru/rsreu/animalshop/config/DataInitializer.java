package ru.rsreu.animalshop.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import ru.rsreu.animalshop.entity.Breed;
import ru.rsreu.animalshop.entity.Category;
import ru.rsreu.animalshop.repository.BreedRepository;
import ru.rsreu.animalshop.repository.CategoryRepository;

import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {
    private final CategoryRepository categoryRepository;
    private final BreedRepository breedRepository;

    public DataInitializer(CategoryRepository categoryRepository, BreedRepository breedRepository) {
        this.categoryRepository = categoryRepository;
        this.breedRepository = breedRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (categoryRepository.count() == 0) {
            List<Category> categories = categoryRepository.saveAll(List.of(
                    new Category("Коты", "Домашние кошки"),
                    new Category("Собаки", "Домашние собаки"),
                    new Category("Птицы", "Попугаи и другие"),
                    new Category("Экзотика", "Рептилии и пр.")
            ));

            // Создаём породы для каждой категории
            for (Category cat : categories) {
                switch (cat.getName()) {
                    case "Коты":
                        breedRepository.saveAll(List.of(
                                new Breed("Сиамский", cat),
                                new Breed("Персидский", cat),
                                new Breed("Британский", cat)
                        ));
                        break;
                    case "Собаки":
                        breedRepository.saveAll(List.of(
                                new Breed("Лабрадор", cat),
                                new Breed("Овчарка", cat),
                                new Breed("Такса", cat)
                        ));
                        break;
                    case "Птицы":
                        breedRepository.saveAll(List.of(
                                new Breed("Волнистый попугай", cat),
                                new Breed("Какаду", cat),
                                new Breed("Ара", cat)
                        ));
                        break;
                    case "Экзотика":
                        breedRepository.saveAll(List.of(
                                new Breed("Бородатая агама", cat),
                                new Breed("Королевский питон", cat),
                                new Breed("Игуана", cat)
                        ));
                        break;
                }
            }
        }
    }
}
