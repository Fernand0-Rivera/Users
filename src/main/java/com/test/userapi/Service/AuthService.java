package com.test.userapi.Service;

import com.test.userapi.Model.User;
import com.test.userapi.Security.AESUtils;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserService userService;

    public AuthService(UserService userService) {
        this.userService = userService;
    }

    public String login(String taxId, String password) {
        User user = userService.getAllUsers().stream()
                .filter(u -> u.getTaxId()
                        .equalsIgnoreCase(taxId))
                .findFirst()
                .orElseThrow(() -> new SecurityException("Credenciales no válidas"));

        String encryptedPassword = AESUtils.encrypt(password);

        if (!user.getPassword().equals(encryptedPassword)) {
            throw new SecurityException("Credenciales no válidas");
        }
        return "Inicio de sesión exitoso";
    }
}