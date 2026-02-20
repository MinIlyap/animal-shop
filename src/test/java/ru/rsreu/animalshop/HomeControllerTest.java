package ru.rsreu.animalshop;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;
import ru.rsreu.animalshop.controller.HomeController;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(HomeController.class)
public class HomeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    public void shouldReturnHomePage() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(view().name("home"))
                .andExpect(model().attributeExists("animals"));
    }

    @Test
    public void shouldContainAnimalListInModel() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(model().attribute("animals", hasSize(4)))
                .andExpect(model().attribute("animals", hasItem(
                        allOf(
                                hasProperty("name", is("Снежок")),
                                hasProperty("species", is("Кот")),
                                hasProperty("price", is(15000.0))
                        )
                )));
    }

    @Test
    public void shouldRenderAnimalNamesInHtml() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(content().string(containsString("Снежок")))
                .andExpect(content().string(containsString("Кеша")))
                .andExpect(content().string(containsString("Рио")))
                .andExpect(content().string(containsString("Джек")));

    }
}
