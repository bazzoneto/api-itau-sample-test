package com.example.dto;

import javax.validation.constraints.NotBlank;

public class PasswordRequestDTO {

    @NotBlank(message = "Senha não pode ser vazia.")
    private String password;

    public PasswordRequestDTO() {
    }

    public PasswordRequestDTO(String password) {
        this.password = password;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
