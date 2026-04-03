package ru.rsreu.animalshop.client;

import org.springframework.boot.CommandLineRunner;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestClientException;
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
    private final String apiBaseUrl = "http://localhost:8080";
    private final String tokenUri = "/oauth2/token";

    private final String firstClientId = "animalshop-client";
    private final String firstClientSecret = "secret123";
    private final String firstClientScope = "read write";

    private final String secondClientId = "animalshop-client-writtable";
    private final String secondClientSecret = "123";
    private final String secondClientScope = "read write delete";

    private String accessToken;

    @Override
    public void run(String... args) {
        System.out.println("Animal Shop OAuth2 REST Client Demo\n");

        try {
            obtainAccessToken(firstClientId, firstClientSecret, firstClientScope);

            System.out.println("--- GET /api/animals (requires scope 'read') ---");
            List<AnimalResponse> animals = getAllAnimals();
            if (animals.isEmpty()) {
                System.out.println("Список животных пуст");
            } else {
                animals.forEach(a -> System.out.println(a.getName() + " | " + a.getPrice() + " руб."));
            }

            System.out.println("\n--- POST /api/animals (requires scope 'read' and 'write') ---");
            AnimalForm newAnimal = createTestAnimal();
            AnimalResponse created = createAnimal(newAnimal);
            System.out.println("Создано: " + created.getName() + " (ID: " + created.getId() + ", цена: " + created.getPrice() + " руб.)");

            System.out.println("\n--- PUT /api/animals/" + created.getId() + " ---");
            newAnimal.setPrice(30000.0);
            AnimalResponse updated = updateAnimal(created.getId(), newAnimal);
            System.out.println("Цена обновлена: " + updated.getPrice() + " руб.");

            obtainAccessToken(secondClientId, secondClientSecret, secondClientScope);

            System.out.println("\n--- DELETE /api/animals/ (requires scope 'read', 'write' and 'delete')" + created.getId() + " ---");
            deleteAnimal(created.getId());
            System.out.println("Животное удалено");

            System.out.println("\n--- POST /api/orders (requires scope 'read' and 'write') ---");
            OrderForm orderForm = new OrderForm(3L, 2);
            OrderResponse order = createOrder(orderForm);
            System.out.println("Заказ создан: ID=" + order.getId() + ", сумма=" + order.getTotalPrice());

        } catch (Exception e) {
            System.err.println("Ошибка при выполнении запросов: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void obtainAccessToken(String clientId, String clientSecret, String scope) {
        System.out.println("Запрос access token...");
        HttpHeaders headers = new HttpHeaders();
        headers.setBasicAuth(clientId, clientSecret);
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);
        headers.setAccept(List.of(MediaType.APPLICATION_JSON));

        MultiValueMap<String, String> body = new LinkedMultiValueMap<>();
        body.add("grant_type", "client_credentials");
        body.add("scope", scope);

        HttpEntity<MultiValueMap<String, String>> request = new HttpEntity<>(body, headers);

        try {
            Map<String, Object> response = restTemplate.postForObject(apiBaseUrl + tokenUri, request, Map.class);
            if (response == null || !response.containsKey("access_token")) {
                throw new RuntimeException("Не удалось получить access token: ответ не содержит access_token");
            }
            this.accessToken = (String) response.get("access_token");
            System.out.println("Access token получен успешно");
        } catch (RestClientException e) {
            throw new RuntimeException("Ошибка при получении токена: " + e.getMessage(), e);
        }
    }

    private HttpHeaders createAuthHeaders() {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setAccept(List.of(MediaType.APPLICATION_JSON));
        headers.setBearerAuth(accessToken);

        return headers;
    }

    private List<AnimalResponse> getAllAnimals() {
        ResponseEntity<List<AnimalResponse>> response = restTemplate.exchange(
                apiBaseUrl + "/api/animals",
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<>() {}
        );

        return response.getBody();
    }

    private AnimalResponse createAnimal(AnimalForm animalForm) {
        HttpEntity<AnimalForm> request = new HttpEntity<>(animalForm, createAuthHeaders());
        ResponseEntity<AnimalResponse> response = restTemplate.exchange(
                apiBaseUrl + "/api/animals",
                HttpMethod.POST,
                request,
                AnimalResponse.class
        );

        return response.getBody();
    }

    private AnimalResponse updateAnimal(Long id, AnimalForm animalForm) {
        HttpEntity<AnimalForm> request = new HttpEntity<>(animalForm, createAuthHeaders());
        ResponseEntity<AnimalResponse> response = restTemplate.exchange(
                apiBaseUrl + "/api/animals/" + id,
                HttpMethod.PUT,
                request,
                AnimalResponse.class
        );

        return response.getBody();
    }

    private void deleteAnimal(Long id) {
        HttpEntity<Void> request = new HttpEntity<>(createAuthHeaders());
        restTemplate.exchange(
                apiBaseUrl + "/api/animals/" + id,
                HttpMethod.DELETE,
                request,
                Void.class
        );
    }

    private OrderResponse createOrder(OrderForm orderForm) {
        HttpEntity<OrderForm> request = new HttpEntity<>(orderForm, createAuthHeaders());
        ResponseEntity<OrderResponse> response = restTemplate.exchange(
                apiBaseUrl + "/api/orders",
                HttpMethod.POST,
                request,
                OrderResponse.class
        );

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