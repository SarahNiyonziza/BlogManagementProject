package org.example.blogmanagement.Dto;

import lombok.Data;

@Data
public class AuthRequest {
    private String email;
    private String password;
}
