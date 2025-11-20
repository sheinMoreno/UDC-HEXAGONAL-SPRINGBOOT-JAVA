package co.edu.udec.smoreno.hexagonal.core.service.dto;

import lombok.Data;

@Data
public class RegisterRequest {
    private String userName;
    private String email;
    private String password;
    private String role;
}

