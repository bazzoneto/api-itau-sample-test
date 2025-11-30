package com.example.service;

import com.example.model.Password;

public interface PasswordService {

    /**
     * Apenas valida a senha usando a regra de negócio (PasswordUtils).
     */
    boolean isValid(String rawPassword);

    /**
     * Valida a senha e salva o registro no banco (senha + se é válida).
     */
    Password validateAndSave(String rawPassword);
}
