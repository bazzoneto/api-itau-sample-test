package com.example.impl;

import com.example.model.Password;
import com.example.repository.PasswordRepository;
import com.example.service.PasswordService;
import com.example.utils.PasswordUtils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PasswordServiceImpl implements PasswordService {

    private final PasswordRepository passwordRepository;

    @Autowired
    public PasswordServiceImpl(PasswordRepository passwordRepository) {
        this.passwordRepository = passwordRepository;
    }

    @Override
    public boolean isValid(String rawPassword) {
        return PasswordUtils.isValid(rawPassword);
    }

    @Override
    @Transactional
    public Password validateAndSave(String rawPassword) {
        boolean valid = PasswordUtils.isValid(rawPassword);

        Password password = new Password();
        password.setPassword(rawPassword);
        password.setValid(valid);

        return passwordRepository.save(password);
    }
}
