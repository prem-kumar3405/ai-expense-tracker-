package com.example.backend.dto;

import lombok.Data;

@Data
public class RegisterRequest {

    private long id;
    private String name;
    private String email;
    private String password;
}
