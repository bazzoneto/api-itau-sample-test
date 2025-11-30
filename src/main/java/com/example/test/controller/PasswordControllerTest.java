package com.example.test.controller;

import com.example.controller.PasswordController;
import com.example.dto.PasswordRequestDTO;
import com.example.service.PasswordService;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.anyString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(controllers = PasswordController.class)
class PasswordControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private PasswordService passwordService;

    @Test
    void deveRetornarOkComSenhaValida() throws Exception {
        PasswordRequestDTO requestDTO = new PasswordRequestDTO("Senha123!");

        Mockito.when(passwordService.isValid(anyString())).thenReturn(true);

        mockMvc.perform(
                post("/api/passwords/validate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDTO))
        )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.valid").value(true));
    }

    @Test
    void deveRetornarOkComSenhaInvalida() throws Exception {
        PasswordRequestDTO requestDTO = new PasswordRequestDTO("abc");

        Mockito.when(passwordService.isValid(anyString())).thenReturn(false);

        mockMvc.perform(
                post("/api/passwords/validate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDTO))
        )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.valid").value(false));
    }

    @Test
    void deveRetornarBadRequestQuandoSenhaVazia() throws Exception {
        PasswordRequestDTO requestDTO = new PasswordRequestDTO("");

        mockMvc.perform(
                post("/api/passwords/validate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDTO))
        )
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$[0].defaultMessage").value("Senha não pode ser vazia."));
    }
}
