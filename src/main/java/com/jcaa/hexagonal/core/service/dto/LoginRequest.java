package co.edu.udec.smoreno.hexagonal.core.service.dto;

import lombok.Data;

@Data
public class LoginRequest {
    private String email;
    private String password;
}

