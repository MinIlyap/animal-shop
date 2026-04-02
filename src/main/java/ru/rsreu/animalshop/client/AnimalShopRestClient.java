package ru.rsreu.animalshop.client;

import org.springframework.boot.CommandLineRunner;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import ru.rsreu.animalshop.entity.dto.*;

import java.util.List;

@Component
public class AnimalShopRestClient implements CommandLineRunner {

    private final RestTemplate restTemplate = new RestTemplate();
    private final String baseUrl = "http://localhost:8080/api";

    private static final String USER_EMAIL = "danil@mail.ru";
    private static final String USER_PASSWORD = "123";

    private static final String ADMIN_EMAIL = "admin@animalshop.ru";
    private static final String ADMIN_PASSWORD = "admin123";

    @Override
    public void run(String... args) {
        System.out.println("--- Animal Shop REST Client ---\n");

        try {
            System.out.println("--- GET /api/animals (public) ---");
            List<AnimalResponse> animals = getAllAnimals();
            animals.forEach(a -> System.out.println("ID: " + a.getId() + " | " + a.getName() + " | " + a.getPrice() + " руб."));

            System.out.println("\n--- GET /api/categories (authenticated) ---");
            List<CategoryResponse> categories = getAllCategories();
            categories.forEach(c -> System.out.println("ID: " + c.getId() + " | " + c.getName()));

            System.out.println("\n--- GET /api/breeds (authenticated) ---");
            List<BreedResponse> breeds = getAllBreeds();
            breeds.forEach(b -> System.out.println("ID: " + b.getId() + " | " + b.getName() + " | Категория: " + b.getCategoryName()));

            System.out.println("\n=== ADMIN OPERATIONS ===");

            System.out.println("\n--- POST /api/categories (admin) ---");
            CategoryForm newCategory = new CategoryForm();
            newCategory.setName("Грызуны");
            newCategory.setDescription("Хомяки, морские свинки, шиншиллы");
            CategoryResponse createdCategory = createCategory(newCategory);
            System.out.println("Создана категория: " + createdCategory.getName() + " (ID: " + createdCategory.getId() + ")");

            System.out.println("\n--- PUT /api/categories/" + createdCategory.getId() + " ---");
            createdCategory.setDescription("Хомяки, морские свинки, шиншиллы, песчанки");
            CategoryResponse updatedCategory = updateCategory(createdCategory.getId(), createdCategory);
            System.out.println("Обновлено описание: " + updatedCategory.getDescription());

            System.out.println("\n--- DELETE /api/categories/" + createdCategory.getId() + " ---");
            deleteCategory(createdCategory.getId());
            System.out.println("Категория удалена");

            System.out.println("\n--- POST /api/breeds (admin) ---");
            BreedForm newBreed = new BreedForm();
            newBreed.setName("Мейн-кун");
            newBreed.setCategoryId(1L);
            BreedResponse createdBreed = createBreed(newBreed);
            System.out.println("Создана порода: " + createdBreed.getName() + " (ID: " + createdBreed.getId() + ")");

            System.out.println("\n--- PUT /api/breeds/" + createdBreed.getId() + " ---");
            createdBreed.setName("Мейн-кун (длинношерстный)");
            BreedResponse updatedBreed = updateBreed(createdBreed.getId(), createdBreed);
            System.out.println("Обновлено имя: " + updatedBreed.getName());

            System.out.println("\n--- DELETE /api/breeds/" + createdBreed.getId() + " ---");
            deleteBreed(createdBreed.getId());
            System.out.println("Порода удалена");

            System.out.println("\n--- POST /api/animals (admin) ---");
            AnimalForm newAnimal = createTestAnimal();
            AnimalResponse createdAnimal = createAnimal(newAnimal);
            System.out.println("Создано животное: " + createdAnimal.getName() + " (ID: " + createdAnimal.getId() + ")");

            System.out.println("\n--- PUT /api/animals/" + createdAnimal.getId() + " ---");
            newAnimal.setPrice(30000.0);
            AnimalResponse updatedAnimal = updateAnimal(createdAnimal.getId(), newAnimal);
            System.out.println("Цена обновлена: " + updatedAnimal.getPrice());

            System.out.println("\n--- DELETE /api/animals/" + createdAnimal.getId() + " ---");
            deleteAnimal(createdAnimal.getId());
            System.out.println("Животное удалено");

            System.out.println("\n=== ORDER OPERATIONS (authenticated user) ===");
            System.out.println("\n--- POST /api/orders ---");
            OrderForm orderForm = new OrderForm();
            orderForm.setAnimalId(5L);
            orderForm.setQuantity(2);
            OrderResponse order = createOrder(orderForm);
            System.out.println("Заказ создан: ID=" + order.getId() + ", сумма=" + order.getTotalPrice());

            System.out.println("\n--- GET /api/orders ---");
            List<OrderResponse> userOrders = getUserOrders();
            userOrders.forEach(o ->
                    System.out.println("Заказ #" + o.getId() + " | Животное: " + o.getAnimalName() + " | Кол-во: " + o.getQuantity()));

        } catch (Exception e) {
            System.err.println("Ошибка: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private List<AnimalResponse> getAllAnimals() {
        ResponseEntity<List<AnimalResponse>> response = restTemplate.exchange(
                baseUrl + "/animals",
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<>() {}
        );
        return response.getBody();
    }

    private AnimalResponse createAnimal(AnimalForm animalForm) {
        HttpEntity<AnimalForm> request = new HttpEntity<>(animalForm, createAdminAuthHeaders());
        ResponseEntity<AnimalResponse> response = restTemplate.exchange(
                baseUrl + "/animals",
                HttpMethod.POST,
                request,
                AnimalResponse.class
        );
        return response.getBody();
    }

    private AnimalResponse updateAnimal(Long id, AnimalForm animalForm) {
        HttpEntity<AnimalForm> request = new HttpEntity<>(animalForm, createAdminAuthHeaders());
        ResponseEntity<AnimalResponse> response = restTemplate.exchange(
                baseUrl + "/animals/" + id,
                HttpMethod.PUT,
                request,
                AnimalResponse.class
        );
        return response.getBody();
    }

    private void deleteAnimal(Long id) {
        HttpEntity<Void> request = new HttpEntity<>(createAdminAuthHeaders());
        restTemplate.exchange(
                baseUrl + "/animals/" + id,
                HttpMethod.DELETE,
                request,
                Void.class
        );
    }

    private List<CategoryResponse> getAllCategories() {
        HttpEntity<Void> request = new HttpEntity<>(createUserAuthHeaders());
        ResponseEntity<List<CategoryResponse>> response = restTemplate.exchange(
                baseUrl + "/categories",
                HttpMethod.GET,
                request,
                new ParameterizedTypeReference<>() {}
        );
        return response.getBody();
    }

    private CategoryResponse createCategory(CategoryForm categoryForm) {
        HttpEntity<CategoryForm> request = new HttpEntity<>(categoryForm, createAdminAuthHeaders());
        ResponseEntity<CategoryResponse> response = restTemplate.exchange(
                baseUrl + "/categories",
                HttpMethod.POST,
                request,
                CategoryResponse.class
        );
        return response.getBody();
    }

    private CategoryResponse updateCategory(Long id, CategoryResponse categoryResponse) {
        HttpEntity<CategoryResponse> request = new HttpEntity<>(categoryResponse, createAdminAuthHeaders());
        ResponseEntity<CategoryResponse> response = restTemplate.exchange(
                baseUrl + "/categories/" + id,
                HttpMethod.PUT,
                request,
                CategoryResponse.class
        );
        return response.getBody();
    }

    private void deleteCategory(Long id) {
        HttpEntity<Void> request = new HttpEntity<>(createAdminAuthHeaders());
        restTemplate.exchange(
                baseUrl + "/categories/" + id,
                HttpMethod.DELETE,
                request,
                Void.class
        );
    }

    private List<BreedResponse> getAllBreeds() {
        HttpEntity<Void> request = new HttpEntity<>(createUserAuthHeaders());
        ResponseEntity<List<BreedResponse>> response = restTemplate.exchange(
                baseUrl + "/breeds",
                HttpMethod.GET,
                request,
                new ParameterizedTypeReference<>() {}
        );
        return response.getBody();
    }

    private BreedResponse createBreed(BreedForm breedForm) {
        HttpEntity<BreedForm> request = new HttpEntity<>(breedForm, createAdminAuthHeaders());
        ResponseEntity<BreedResponse> response = restTemplate.exchange(
                baseUrl + "/breeds",
                HttpMethod.POST,
                request,
                BreedResponse.class
        );
        return response.getBody();
    }

    private BreedResponse updateBreed(Long id, BreedResponse breedResponse) {
        HttpEntity<BreedResponse> request = new HttpEntity<>(breedResponse, createAdminAuthHeaders());
        ResponseEntity<BreedResponse> response = restTemplate.exchange(
                baseUrl + "/breeds/" + id,
                HttpMethod.PUT,
                request,
                BreedResponse.class
        );
        return response.getBody();
    }

    private void deleteBreed(Long id) {
        HttpEntity<Void> request = new HttpEntity<>(createAdminAuthHeaders());
        restTemplate.exchange(
                baseUrl + "/breeds/" + id,
                HttpMethod.DELETE,
                request,
                Void.class
        );
    }

    private OrderResponse createOrder(OrderForm orderForm) {
        HttpEntity<OrderForm> request = new HttpEntity<>(orderForm, createUserAuthHeaders());
        ResponseEntity<OrderResponse> response = restTemplate.exchange(
                baseUrl + "/orders",
                HttpMethod.POST,
                request,
                OrderResponse.class
        );
        return response.getBody();
    }

    private List<OrderResponse> getUserOrders() {
        HttpEntity<Void> request = new HttpEntity<>(createUserAuthHeaders());
        ResponseEntity<List<OrderResponse>> response = restTemplate.exchange(
                baseUrl + "/orders",
                HttpMethod.GET,
                request,
                new ParameterizedTypeReference<>() {}
        );
        return response.getBody();
    }

    private HttpHeaders createUserAuthHeaders() {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setAccept(List.of(MediaType.APPLICATION_JSON));
        headers.setBasicAuth(USER_EMAIL, USER_PASSWORD);
        return headers;
    }

    private HttpHeaders createAdminAuthHeaders() {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setAccept(List.of(MediaType.APPLICATION_JSON));
        headers.setBasicAuth(ADMIN_EMAIL, ADMIN_PASSWORD);
        return headers;
    }

    private AnimalForm createTestAnimal() {
        AnimalForm form = new AnimalForm();
        form.setName("Тигрёнок Симба");
        form.setAge(2);
        form.setBreedId(2L);
        form.setPrice(25000.0);
        return form;
    }
}