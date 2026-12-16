package com.shophere.user.service;

import com.shophere.user.dto.UserRegistrationRequest;
import com.shophere.user.dto.UserResponse;
import com.shophere.user.entity.User;
import com.shophere.user.exceptions.DuplicateEmailException;
import com.shophere.user.repository.UserRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserService userService;

    @Test
    void shouldRegisterUserSuccessfully() {

        UserRegistrationRequest request =
                new UserRegistrationRequest(
                        "Arun",
                        "Kumar",
                        "ARUN@example.com",
                        "Shop@12345"
                );

        when(userRepository.existsByEmail(
                "arun@example.com"))
                .thenReturn(false);

        when(passwordEncoder.encode(
                "Shop@12345"))
                .thenReturn("mocked-password-hash");

        when(userRepository.saveAndFlush(
                any(User.class)))
                .thenAnswer(invocation -> {

                    User user = invocation.getArgument(0);

                    assertEquals(
                            "mocked-password-hash",
                            user.getPasswordHash()
                    );

                    return user;
                });

        UserResponse response =
                userService.register(request);

        assertEquals("Arun", response.firstName());

        assertEquals(
                "arun@example.com",
                response.email()
        );

        assertEquals("CUSTOMER", response.role());

        assertTrue(response.active());

        verify(userRepository)
                .saveAndFlush(any(User.class));
    }

    @Test
    void shouldRejectDuplicateEmail() {

        UserRegistrationRequest request =
                new UserRegistrationRequest(
                        "Arun",
                        "Kumar",
                        "arun@example.com",
                        "Shop@12345"
                );

        when(userRepository.existsByEmail(
                "arun@example.com"))
                .thenReturn(true);

        assertThrows(
                DuplicateEmailException.class,
                () -> userService.register(request)
        );

        verifyNoInteractions(passwordEncoder);

        verify(userRepository, never())
                .saveAndFlush(any(User.class));
    }
}