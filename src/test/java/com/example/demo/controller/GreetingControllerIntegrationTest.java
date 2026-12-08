package com.example.demo.controller;

import com.example.demo.SpringbootGithubActionsApplication;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(classes = SpringbootGithubActionsApplication.class)
@AutoConfigureMockMvc
class GreetingControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldReturnGreetingForProvidedName() throws Exception {
        mockMvc.perform(get("/api/greeting").param("name", "Minakshi"))
                .andExpect(status().isOk())
                .andExpect(content().string(
                        "Hello, Minakshi! Welcome to Spring Boot."));
    }

    @Test
    void shouldUseDefaultNameWhenNameIsNotProvided() throws Exception {
        mockMvc.perform(get("/api/greeting"))
                .andExpect(status().isOk())
                .andExpect(content().string(
                        "Hello, Developer! Welcome to Spring Boot."));
    }
}
