package ru.rsreu.animalshop.client;

import org.springframework.boot.CommandLineRunner;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import ru.rsreu.animalshop.entity.dto.AnimalForm;
import ru.rsreu.animalshop.entity.dto.AnimalResponse;
import ru.rsreu.animalshop.entity.dto.OrderForm;
import ru.rsreu.animalshop.entity.dto.OrderResponse;

import java.util.List;
import java.util.Map;

@Component
public class AnimalShopRestClient implements CommandLineRunner {

    private final RestTemplate restTemplate = new RestTemplate();
    private final String baseUrl = "http://localhost:8080";
    private static final String CLIENT_ID = "animalshop-client";
    private static final String CLIENT_SECRET = "secret123";

    private String accessToken;

    @Override
    public void run(String... args) throws Exception {
        System.out.println("=== Animal Shop OAuth2 REST Client Demo ===\n");

        // 1. Получаем токен
        obtainAccessToken();

        try {
            System.out.println("--- GET /api/animals ---");
            List<AnimalResponse> animals = getAllAnimals();
            animals.forEach(a -> System.out.println("ID: " + a.getId() + " | " + a.getName() + " | " + a.getPrice() + " руб."));

            System.out.println("\n--- POST /api/animals ---");
            AnimalForm newAnimal = createTestAnimal();
            AnimalResponse created = createAnimal(newAnimal);
            System.out.println("Создано: " + created.getName() + " (ID: " + created.getId() + ")");

            System.out.println("\n--- PUT /api/animals/" + created.getId() + " ---");
            newAnimal.setPrice(1800.0);
            AnimalResponse updated = updateAnimal(created.getId(), newAnimal);
            System.out.println("Обновлено. Новая цена: " + updated.getPrice());

            System.out.println("\n--- DELETE /api/animals/" + created.getId() + " ---");
            deleteAnimal(created.getId());
            System.out.println("Животное удалено");

            System.out.println("\n--- POST /api/orders ---");
            OrderForm orderForm = new OrderForm(5L, 2);
            OrderResponse order = createOrder(orderForm);
            System.out.println("Заказ создан! ID: " + order.getId());

        } catch (Exception e) {
            System.err.println("Ошибка: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Получение токена через Client Credentials Grant
    private void obtainAccessToken() {
        String tokenUrl = baseUrl + "/oauth2/token";

        HttpHeaders headers = new HttpHeaders();
        headers.setBasicAuth(CLIENT_ID, CLIENT_SECRET);
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

        String body = "grant_type=client_credentials&scope=write";

        HttpEntity<String> request = new HttpEntity<>(body, headers);

        Map<String, Object> response = restTemplate.postForObject(tokenUrl, request, Map.class);

        this.accessToken = (String) response.get("access_token");
        System.out.println("Access Token получен успешно (тип: " + response.get("token_type") + ")");
    }

    private HttpHeaders createAuthHeaders() {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setAccept(List.of(MediaType.APPLICATION_JSON));
        headers.setBearerAuth(accessToken);
        return headers;
    }

    // ====================== REST методы ======================

    private List<AnimalResponse> getAllAnimals() {
        ResponseEntity<List<AnimalResponse>> response = restTemplate.exchange(
                baseUrl + "/api/animals",
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<>() {}
        );
        return response.getBody();
    }

    private AnimalResponse createAnimal(AnimalForm animalForm) {
        HttpEntity<AnimalForm> request = new HttpEntity<>(animalForm, createAuthHeaders());
        ResponseEntity<AnimalResponse> response = restTemplate.exchange(
                baseUrl + "/api/animals", HttpMethod.POST, request, AnimalResponse.class);
        return response.getBody();
    }

    private AnimalResponse updateAnimal(Long id, AnimalForm animalForm) {
        HttpEntity<AnimalForm> request = new HttpEntity<>(animalForm, createAuthHeaders());
        ResponseEntity<AnimalResponse> response = restTemplate.exchange(
                baseUrl + "/api/animals/" + id, HttpMethod.PUT, request, AnimalResponse.class);
        return response.getBody();
    }

    private void deleteAnimal(Long id) {
        HttpEntity<Void> request = new HttpEntity<>(createAuthHeaders());
        restTemplate.exchange(baseUrl + "/api/animals/" + id, HttpMethod.DELETE, request, Void.class);
    }

    private OrderResponse createOrder(OrderForm orderForm) {
        HttpEntity<OrderForm> request = new HttpEntity<>(orderForm, createAuthHeaders());
        ResponseEntity<OrderResponse> response = restTemplate.exchange(
                baseUrl + "/api/orders", HttpMethod.POST, request, OrderResponse.class);
        return response.getBody();
    }

    private AnimalForm createTestAnimal() {
        AnimalForm form = new AnimalForm();
        form.setName("Панда Бао");
        form.setAge(4);
        form.setBreedId(3L);
        form.setPrice(45000.0);
        return form;
    }
}