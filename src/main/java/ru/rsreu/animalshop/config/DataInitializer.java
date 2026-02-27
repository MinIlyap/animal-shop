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

    public DataInitializer(CategoryRepository categoryRepository,
                                BreedRepository breedRepository) {
        this.categoryRepository = categoryRepository;
        this.breedRepository = breedRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println(">>> MongoDataInitializer запущен");
        if (categoryRepository.count() == 0) {
            Category cats = categoryRepository.save(new Category("Коты", "Домашние кошки"));
            Category dogs = categoryRepository.save(new Category("Собаки", "Домашние собаки"));
            Category birds = categoryRepository.save(new Category("Птицы", "Попугаи и другие"));
            Category exotic = categoryRepository.save(new Category("Экзотика", "Рептилии и пр."));

            breedRepository.saveAll(List.of(
                    new Breed("Сиамский", cats.getId()),
                    new Breed("Персидский", cats.getId()),
                    new Breed("Лабрадор", dogs.getId()),
                    new Breed("Овчарка", dogs.getId()),
                    new Breed("Волнистый попугай", birds.getId()),
                    new Breed("Какаду", birds.getId()),
                    new Breed("Бородатая агама", exotic.getId()),
                    new Breed("Королевский питон", exotic.getId())
            ));
        }
    }
}
