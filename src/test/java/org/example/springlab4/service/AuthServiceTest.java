package org.example.springlab4.service;


import org.example.springlab4.model.dto.RegisterRequest;
import org.example.springlab4.model.entity.User;
import org.example.springlab4.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class AuthServiceTest {
    @Mock
    private UserRepository userRepository;
    @Mock
    private PasswordEncoder passwordEncoder;
    @InjectMocks
    private AuthService authService;

    @Test
    void shouldRegisterUser() {
        RegisterRequest request = new RegisterRequest();
        request.setEmail("test@test.com");
        request.setName("hello");
        request.setPassword(null);
        boolean result = authService.register(request);
        assertTrue(result);
    }

    @Test
    void shouldNotRegisterUser() {
        RegisterRequest request = new RegisterRequest();
        request.setEmail("test@test.com");
        request.setName("hello");
        request.setPassword(null);
        when(userRepository.findByEmail("test@test.com")).thenReturn(Optional.of(new User()));
        boolean result = authService.register(request);
        assertFalse(result);
    }
}
