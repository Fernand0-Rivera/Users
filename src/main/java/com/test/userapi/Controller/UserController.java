package com.test.userapi.Controller;

import com.test.userapi.DTO.Request.CreateUserRequest;
import com.test.userapi.DTO.Request.PatchUserRequest;
import com.test.userapi.Model.User;
import com.test.userapi.Service.UserService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    /*
     * GET /users
     * /users
     * /users?sortedBy=name
     * /users?filter=name+co+user
     */
    @GetMapping
    @Tag(name = "VISUALIZAR USUARIOS", description = "EndPoint con la tarea de mostrar los usuario de igual manera a filtrarlos")
    public List<User> getUsers(@RequestParam(required = false) String sortedBy,
                                @RequestParam(required = false) String filter) {
        return userService.getUsers(sortedBy, filter);
    }

    /*
     * POST /users
     * Crea un nuevo usuario
     */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Tag(name = "CREAR USUARIO", description = "EndPoint encargado de crear un nuevo usuario")
    public User createUser(@Valid @RequestBody CreateUserRequest request) {
        return userService.createUser(request);
    }

    /*
     * PATCH /users/{id}
     * Actualiza parcialmente un usuario
     */
    @PatchMapping("/{id}")
    @Tag(name = "ACTUALIZAR DATOS", description = "EndPoint encargado de actualizar ciertos datos especificos del usuario")
    public User updateUser(@PathVariable UUID id,
                           @RequestBody PatchUserRequest request) {
        return userService.updateUser(id, request);
    }

    /*
     * DELETE /users/{id}
     * Elimina un usuario
     */
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Tag(name = "BORRAR USUARIO", description = "EndPoint encargado de borrar usuario mediante su ID")
    public void deleteUser(@PathVariable UUID id) {
        userService.deleteUser(id);
    }
}