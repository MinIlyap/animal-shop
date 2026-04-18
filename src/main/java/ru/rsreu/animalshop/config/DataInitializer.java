package ru.rsreu.animalshop.config;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import ru.rsreu.animalshop.entity.*;
import ru.rsreu.animalshop.repository.BreedRepository;
import ru.rsreu.animalshop.repository.CategoryRepository;
import ru.rsreu.animalshop.repository.UserRepository;

import java.util.List;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {
    private final CategoryRepository categoryRepository;
    private final BreedRepository breedRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        if (categoryRepository.count() == 0) {
            List<Category> categories = categoryRepository.saveAll(List.of(
                    new Category("Коты", "Домашние кошки"),
                    new Category("Собаки", "Домашние собаки"),
                    new Category("Птицы", "Попугаи и другие"),
                    new Category("Экзотика", "Рептилии и пр.")
            ));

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

        if (userRepository.findByEmail("admin@animalshop.ru").isEmpty()) {
            User admin = new User(
                    "admin@animalshop.ru",
                    "admin",
                    Gender.MALE
            );

            admin.setRole(Role.ADMIN);
            admin.setPassword(passwordEncoder.encode("admin123"));
            userRepository.save(admin);
            System.out.println("Создан администратор: admin@animalshop.ru / admin123");
        }
    }
}
