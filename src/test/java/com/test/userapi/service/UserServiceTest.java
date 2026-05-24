package com.test.userapi.service;

import com.test.userapi.DTO.Request.CreateUserRequest;
import com.test.userapi.Model.User;
import com.test.userapi.Service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class UserServiceTest {

    private UserService userService;

    @BeforeEach
    void setup() {
        userService = new UserService();
        userService.init(); // carga los 3 usuarios
    }

    @Test
    void shouldReturnAllUsers() {

        List<User> users = userService.getAllUsers();

        assertEquals(3, users.size());
    }

    @Test
    void shouldCreateUser() {

        CreateUserRequest request = new CreateUserRequest();
        request.setEmail("test@mail.com");
        request.setName("test");
        request.setPhone("+525551234567");
        request.setPassword("123456");
        request.setTaxId("DDDD990101XXX");

        User user = userService.createUser(request);

        assertNotNull(user.getId());
        assertEquals("test@mail.com", user.getEmail());
    }

    @Test
    void shouldDeleteUser() {

        User user = userService.getAllUsers().get(0);

        userService.deleteUser(user.getId());

        assertEquals(2, userService.getAllUsers().size());
    }
}