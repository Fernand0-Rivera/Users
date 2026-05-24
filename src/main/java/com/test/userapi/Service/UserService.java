package com.test.userapi.Service;

import com.test.userapi.DTO.Request.CreateUserRequest;
import com.test.userapi.DTO.Request.PatchUserRequest;
import com.test.userapi.Model.Address;
import com.test.userapi.Model.User;
import com.test.userapi.Security.AESUtils;
import com.test.userapi.Validation.AndresFormatValidator;
import com.test.userapi.Validation.RFCValidator;
import jakarta.annotation.PostConstruct;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

@Service
@Log4j2
public class UserService {

    private final List<User> users = new ArrayList<>();

    @PostConstruct
    public void init() {
        users.add(User.builder()
                .id(UUID.randomUUID())
                .email("user1@mail.com")
                .name("user1")
                .phone("+15555555555")
                .password(AESUtils.encrypt("password123"))
                .taxId("AARR990101XXX")
                .createdAt(horaMadagascar())
                .addresses(List.of(new Address(1, "workaddress", "street No. 1", "UK"),
                                new Address(2, "homeaddress", "street No. 2", "AU"))).build());

        users.add(User.builder()
                .id(UUID.randomUUID())
                .email("user2@mail.com")
                .name("user2")
                .phone("+525551234567")
                .password(AESUtils.encrypt("password456"))
                .taxId("BBBB990101XXX")
                .createdAt(horaMadagascar())
                .addresses(new ArrayList<>())
                .build()
        );

        users.add(User.builder()
                .id(UUID.randomUUID())
                .email("user3@mail.com")
                .name("user3")
                .phone("+349998887777")
                .password(AESUtils.encrypt("password789"))
                .taxId("CCCC990101XXX")
                .createdAt(horaMadagascar())
                .addresses(new ArrayList<>())
                .build()
        );
    }

    public List<User> getUsers(String sortedBy, String filter) {
        List<User> result = new ArrayList<>(users);

        if (filter != null && !filter.isBlank()) {
            result = applyFilter(result, filter);
        }

        if (sortedBy != null && !sortedBy.isBlank()) {
            result.sort(getComparator(sortedBy));
        }
        return result;
    }

    public List<User> getAllUsers() {
        return users;
    }

    public User createUser(CreateUserRequest request) {
        validateRequest(request);

        if(userExists(request.getTaxId())){throw new IllegalStateException("tax_id ya existe");}

        User user = buildUser(request);
        users.add(user);
        return user;
    }

    private void validateRequest (CreateUserRequest request){
        if (!RFCValidator.isValid(request.getTaxId())) {
            throw new IllegalArgumentException("Formato RFC no válido");
        }

        if (!AndresFormatValidator.isValid(request.getPhone())) {
            throw new IllegalArgumentException("Formato de teléfono no válido");
        }
    }

    private boolean userExists(String taxId) {
        return users.stream()
                .anyMatch(u -> u.getTaxId().equalsIgnoreCase(taxId));
    }

    private User buildUser(CreateUserRequest request) {
        return User.builder()
                .id(UUID.randomUUID())
                .email(request.getEmail())
                .name(request.getName())
                .phone(request.getPhone())
                .password(AESUtils.encrypt(request.getPassword()))
                .taxId(request.getTaxId())
                .createdAt(horaMadagascar())
                .addresses(request.getAddresses())
                .build();
    }

    public User updateUser(UUID id, PatchUserRequest request) {
        User user = users.stream()
                .filter(u -> u.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        if (request.getEmail() != null) {user.setEmail(request.getEmail());}

        if (request.getName() != null) {user.setName(request.getName());}

        if (request.getPhone() != null) {user.setPhone(request.getPhone());}

        return user;
    }

    public void deleteUser(UUID id) {
        users.removeIf(user -> user.getId().equals(id));
    }

    private List<User> applyFilter(List<User> users, String filter) {
        String[] parts = filter.split("\\+");

        if (parts.length != 3) {
            throw new RuntimeException("Formato de filtro no válido");
        }

        String field = parts[0];
        String operator = parts[1];
        String value = parts[2];

        return users.stream()
                .filter(user -> {
                    String fieldValue = getFieldValue(user, field);
                    return matches(fieldValue, operator, value);
                })
                .collect(Collectors.toList());
    }

    private String getFieldValue(User user, String field) {
        return switch (field) {
            case "id" -> user.getId().toString();

            case "email" -> user.getEmail();

            case "name" -> user.getName();

            case "phone" -> user.getPhone();

            case "tax_id" -> user.getTaxId();

            case "created_at" -> user.getCreatedAt();
            default -> "";
        };
    }

    private boolean matches(String field, String operator, String value) {
        return switch (operator) {
            case "co" -> field.contains(value);

            case "eq" -> field.equals(value);

            case "sw" -> field.startsWith(value);

            case "ew" -> field.endsWith(value);

            default -> false;
        };
    }

    private Comparator<User> getComparator(String sortedBy) {
        return switch (sortedBy) {
            case "email" -> Comparator.comparing(User::getEmail);

            case "name" -> Comparator.comparing(User::getName);

            case "phone" -> Comparator.comparing(User::getPhone);

            case "tax_id" -> Comparator.comparing(User::getTaxId);

            case "created_at" -> Comparator.comparing(User::getCreatedAt);

            default -> Comparator.comparing(User::getId);
        };
    }


    private String horaMadagascar() {
        ZoneId zone = ZoneId.of("Indian/Antananarivo");
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
        return LocalDateTime.now(zone).format(formatter);
    }
}
