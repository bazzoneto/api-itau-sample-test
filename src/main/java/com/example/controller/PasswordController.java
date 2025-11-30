package com.example.controller;

import com.example.dto.PasswordRequestDTO;
import com.example.dto.PasswordResponseDTO;
import com.example.utils.PasswordUtils;

import javax.validation.Valid;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import com.example.service.PasswordService;

@RestController
@RequestMapping("/api/passwords")
public class PasswordController {

    private static final Logger log = LoggerFactory.getLogger(PasswordController.class);

    private final PasswordService passwordService;

    @Autowired
    public PasswordController(PasswordService passwordService) {
        this.passwordService = passwordService;
    }

    @PostMapping("/validate")
    public ResponseEntity<?> validatePassword(@Valid @RequestBody PasswordRequestDTO request,
                                              BindingResult result) {
        log.info("Recebida requisição para validação de senha");

        if (result.hasErrors()) {
            log.warn("Erro de validação no payload da requisição de senha");
            return ResponseEntity.badRequest().body(result.getAllErrors());
        }

        boolean isValid = passwordService.isValid(request.getPassword());
        log.info("Resultado da validação de senha: {}", isValid ? "válida" : "inválida");

        PasswordResponseDTO response = new PasswordResponseDTO(isValid);

        passwordService.validateAndSave(request.getPassword());

        return ResponseEntity.ok(response);
    }
}
