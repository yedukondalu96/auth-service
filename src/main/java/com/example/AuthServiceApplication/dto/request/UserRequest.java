package com.example.AuthServiceApplication.dto.request;

import lombok.Data;

@Data
public class UserRequest {

    private String name;
    private String mobileNumber;
    private String email;
    private String role;
}
