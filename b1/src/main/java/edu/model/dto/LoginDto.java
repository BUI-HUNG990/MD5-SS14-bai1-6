package edu.model.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LoginDto {

    @NotBlank(message = "Username")
    private String username;

    @NotBlank(message = "Password")
    private String password;
}
