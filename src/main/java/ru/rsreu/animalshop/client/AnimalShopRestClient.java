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

@Component
public class AnimalShopRestClient implements CommandLineRunner {

    private final RestTemplate restTemplate = new RestTemplate();
    private final String baseUrl = "http://localhost:8080/api";
    private static final String USERNAME = "ilyapril123@gmail.com";
    private static final String PASSWORD = "123";

    @Override
    public void run(String... args) throws Exception {
        System.out.println("--- Animal Shop REST Client ---\n");

        try {
            System.out.println("--- GET /api/animals ---");
            List<AnimalResponse> animals = getAllAnimals();
            animals.forEach(a -> System.out.println("ID: " + a.getId() + " | " + a.getName() + " | " + a.getPrice() + " руб."));

            System.out.println("\n--- POST /api/animals ---");
            AnimalForm newAnimal = createTestAnimal();
            AnimalResponse created = createAnimal(newAnimal);
            System.out.println("Создано: " + created.getName() + " (ID: " + created.getId() + ")");

            System.out.println("\n--- GET /api/animals/" + created.getId() + " ---");
            AnimalResponse animalById = getAnimalById(created.getId());
            System.out.println("Получено: " + animalById.getName() + ", цена: " + animalById.getPrice());

            System.out.println("\n--- PUT /api/animals/" + created.getId() + " ---");
            newAnimal.setPrice(1500.0);
            AnimalResponse updated = updateAnimal(created.getId(), newAnimal);
            System.out.println("Обновлено. Новая цена: " + updated.getPrice());

            System.out.println("\n--- DELETE /api/animals/" + created.getId() + " ---");
            deleteAnimal(created.getId());
            System.out.println("Животное успешно удалено");

            System.out.println("\n--- POST /api/orders ---");
            OrderForm orderForm = new OrderForm(4L, 3);
            OrderResponse order = createOrder(orderForm);
            System.out.println("Заказ создан! ID: " + order.getId() + ", сумма: " + order.getTotalPrice());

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

    private AnimalResponse getAnimalById(Long id) {
        return restTemplate.getForObject(baseUrl + "/animals/" + id, AnimalResponse.class);
    }

    private AnimalResponse createAnimal(AnimalForm animalForm) {
        HttpEntity<AnimalForm> request = new HttpEntity<>(animalForm, createAuthHeaders());
        ResponseEntity<AnimalResponse> response = restTemplate.exchange(
                baseUrl + "/animals",
                HttpMethod.POST,
                request,
                AnimalResponse.class
        );
        return response.getBody();
    }

    private AnimalResponse updateAnimal(Long id, AnimalForm animalForm) {
        HttpEntity<AnimalForm> request = new HttpEntity<>(animalForm, createAuthHeaders());
        ResponseEntity<AnimalResponse> response = restTemplate.exchange(
                baseUrl + "/animals/" + id,
                HttpMethod.PUT,
                request,
                AnimalResponse.class
        );
        return response.getBody();
    }

    private void deleteAnimal(Long id) {
        HttpEntity<Void> request = new HttpEntity<>(createAuthHeaders());
        restTemplate.exchange(
                baseUrl + "/animals/" + id,
                HttpMethod.DELETE,
                request,
                Void.class
        );
    }

    private OrderResponse createOrder(OrderForm orderForm) {
        HttpEntity<OrderForm> request = new HttpEntity<>(orderForm, createAuthHeaders());
        ResponseEntity<OrderResponse> response = restTemplate.exchange(
                baseUrl + "/orders",
                HttpMethod.POST,
                request,
                OrderResponse.class
        );
        return response.getBody();
    }

    private List<OrderResponse> getUserOrders() {
        HttpEntity<Void> request = new HttpEntity<>(createAuthHeaders());
        ResponseEntity<List<OrderResponse>> response = restTemplate.exchange(
                baseUrl + "/orders",
                HttpMethod.GET,
                request,
                new ParameterizedTypeReference<>() {}
        );
        return response.getBody();
    }

    private HttpHeaders createAuthHeaders() {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setAccept(List.of(MediaType.APPLICATION_JSON));
        headers.setBasicAuth(USERNAME, PASSWORD);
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