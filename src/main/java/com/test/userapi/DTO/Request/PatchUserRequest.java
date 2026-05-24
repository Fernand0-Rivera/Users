package com.test.userapi.DTO.Request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class PatchUserRequest {
    private String email;
    private String phone;
    private String name;
}
