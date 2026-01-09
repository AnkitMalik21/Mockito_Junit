package com.pro.mockito.service;

import com.pro.mockito.model.User;
import com.pro.mockito.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {

    @Mock
    private UserRepository userRepository;// Fake repository

    @Mock
    private EmailService emailService;// Fake email service

    @InjectMocks
    private UserService userService; // Real service with fake dependencies

    @Test
    void testCreateUser_Success(){
        //Arrange
        User inputUser = new User(null,"john","john@test.com");
        User savedUser = new User(1L,"john","john@test.com");

        when(userRepository.existsByEmail("john@test.com")).thenReturn(false);
        when(userRepository.save(inputUser)).thenReturn(savedUser);

        //Act
        User result = userService.createUser(inputUser);

        //Assert
        assertNotNull(result);
        assertEquals(1L,result.getId());

        verify(userRepository).existsByEmail("john@test.com");
        verify(userRepository).save(inputUser);
        verify(emailService).sendWelcomeEmail("john@test.com");

    }
}
