package com.test.userapi.service;

import com.test.userapi.Model.User;
import com.test.userapi.Security.AESUtils;
import com.test.userapi.Service.AuthService;
import com.test.userapi.Service.UserService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock
    private UserService userService;

    @InjectMocks
    private AuthService authService;

    @Test
    void shouldLoginSuccessfully() {

        User user = new User();
        user.setTaxId("AARR990101XXX");
        user.setPassword(AESUtils.encrypt("123456"));

        when(userService.getAllUsers())
                .thenReturn(List.of(user));

        String result = authService.login(
                "AARR990101XXX",
                "123456"
        );

        assertEquals("Login successful", result);
    }

    @Test
    void shouldFailLogin() {

        when(userService.getAllUsers())
                .thenReturn(List.of());

        assertThrows(RuntimeException.class, () -> {
            authService.login("wrong", "123");
        });
    }
}