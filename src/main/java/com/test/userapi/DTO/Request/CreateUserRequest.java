package com.test.userapi.DTO.Request;

import com.test.userapi.Model.Address;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class CreateUserRequest {
    private String email;
    private String name;
    private String phone;
    private String password;
    private String taxId;
    private List<Address> addresses;
}
