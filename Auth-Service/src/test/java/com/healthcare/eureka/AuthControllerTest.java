package com.healthcare.eureka;

import java.util.UUID;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;

import org.springframework.http.MediaType;

import org.springframework.test.web.servlet.MockMvc;

import org.springframework.transaction.annotation.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
public class AuthControllerTest {

    @Autowired
    private MockMvc mockMvc;

    // TEST 1: Register a new user
    @Test
    void registerUserTest() throws Exception {

        String username = "testuser_" + UUID.randomUUID();

        String registerJson = """
                {
                    "username": "%s",
                    "password": "Test@123",
                    "role": "USER"
                }
                """.formatted(username);

        mockMvc.perform(post("/auth/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(registerJson))
                .andExpect(status().isCreated());
    }

    // TEST 2: Login with invalid credentials
    @Test
    void loginWithInvalidCredentialsTest() throws Exception {

        String loginJson = """
                {
                    "username": "unknown_test_user",
                    "password": "WrongPassword123"
                }
                """;

        mockMvc.perform(post("/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(loginJson))
                .andExpect(status().isUnauthorized());
    }

    // TEST 3: Login with missing credentials
    @Test
    void loginWithMissingCredentialsTest() throws Exception {

        String loginJson = """
                {
                    "username": "",
                    "password": ""
                }
                """;

        mockMvc.perform(post("/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(loginJson))
                .andExpect(status().isBadRequest());
    }

    // TEST 4: Register with duplicate username
    @Test
    void registerDuplicateUserTest() throws Exception {

        String username = "duplicate_" + UUID.randomUUID();

        String registerJson = """
                {
                    "username": "%s",
                    "password": "Test@123",
                    "role": "USER"
                }
                """.formatted(username);

        mockMvc.perform(post("/auth/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(registerJson))
                .andExpect(status().isCreated());

        mockMvc.perform(post("/auth/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(registerJson))
                .andExpect(status().isConflict());
    }
}
