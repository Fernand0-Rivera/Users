package com.test.userapi.Controller;

import com.test.userapi.DTO.Request.LoginRequest;
import com.test.userapi.Service.AuthService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    @Tag(name = "Inicio de Sesión", description = "Encargado de realizar el inicio de sesión")
    public String login(@RequestBody LoginRequest request) {
        return authService.login(request.getTaxId(), request.getPassword());
    }
}