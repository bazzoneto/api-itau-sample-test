package com.example.dto;

public class PasswordResponseDTO {

    private boolean valid;

    public PasswordResponseDTO(boolean valid) {
        this.valid = valid;
    }

    public boolean isValid() {
        return valid;
    }

    public void setValid(boolean valid) {
        this.valid = valid;
    }
}
