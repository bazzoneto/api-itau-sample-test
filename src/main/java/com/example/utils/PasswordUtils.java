package com.example.utils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashSet;
import java.util.Set;

public final class PasswordUtils {

    private static final Logger log = LoggerFactory.getLogger(PasswordUtils.class);
    private static final String SPECIAL_CHARS = "!@#$%^&*()-+";

    private PasswordUtils() {
    }

    public static boolean isValid(String password) {
        log.debug("Iniciando validação da senha");

        if (password == null || password.isEmpty()) {
            log.debug("Senha inválida: nula ou vazia");
            return false;
        }

        if (password.length() < 9) {
            log.debug("Senha inválida: tamanho menor que 9 caracteres");
            return false;
        }

        boolean hasDigit = false;
        boolean hasLower = false;
        boolean hasUpper = false;
        boolean hasSpecial = false;

        Set<Character> seen = new HashSet<>();

        for (char c : password.toCharArray()) {
            if (Character.isWhitespace(c)) {
                log.debug("Senha inválida: contém espaço em branco");
                return false;
            }

            if (!Character.isDigit(c)
                    && !Character.isLowerCase(c)
                    && !Character.isUpperCase(c)
                    && SPECIAL_CHARS.indexOf(c) == -1) {
                log.debug("Senha inválida: contém caractere não permitido");
                return false;
            }

            if (!seen.add(c)) {
                log.debug("Senha inválida: contém caractere repetido '{}'", c);
                return false;
            }

            if (Character.isDigit(c)) {
                hasDigit = true;
            } else if (Character.isLowerCase(c)) {
                hasLower = true;
            } else if (Character.isUpperCase(c)) {
                hasUpper = true;
            } else if (SPECIAL_CHARS.indexOf(c) >= 0) {
                hasSpecial = true;
            }
        }

        boolean valid = hasDigit && hasLower && hasUpper && hasSpecial;

        if (!valid) {
            log.debug("Senha inválida: não atende a todos os requisitos de composição");
        } else {
            log.debug("Senha válida");
        }

        return valid;
    }
}
