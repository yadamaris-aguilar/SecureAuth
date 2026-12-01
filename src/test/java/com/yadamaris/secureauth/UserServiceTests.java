
package com.yadamaris.secureauth;

import com.yadamaris.secureauth.model.User;
import com.yadamaris.secureauth.repository.UserRepository;
import com.yadamaris.secureauth.service.UserService;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class UserServiceTests {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    // Test 1: Password hashing
    @Test
    void hashPasswordShouldNotReturnOriginalPassword() {
        String password = "MyPassword123!";

        String hashedPassword = userService.hashPassword(password);

        assertNotEquals(password, hashedPassword);
    }

    // Test 2: Correct password verification
    @Test
    void checkPasswordShouldReturnTrueForCorrectPassword() {
        String password = "MyPassword123!";

        String hashedPassword = userService.hashPassword(password);

        assertTrue(userService.checkPassword(password, hashedPassword));
    }

    // Test 3: Incorrect password verification
    @Test
    void checkPasswordShouldReturnFalseForIncorrectPassword() {
        String password = "MyPassword123!";
        String wrongPassword = "WrongPassword456!";

        String hashedPassword = userService.hashPassword(password);

        assertFalse(userService.checkPassword(wrongPassword, hashedPassword));
    }

    // Test 4: Successful registration
    @Test
    void registerUserShouldSaveNewUser() {
        when(userRepository.existsByEmail("maria@email.com"))
                .thenReturn(false);

        when(userRepository.existsByUsername("maria"))
                .thenReturn(false);

        when(userRepository.save(any(User.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        User savedUser = userService.registerUser(
                "maria",
                "maria@email.com",
                "MyPassword123!"
        );

        assertNotNull(savedUser);
        assertEquals("maria", savedUser.getUsername());
        assertEquals("maria@email.com", savedUser.getEmail());

        assertNotEquals("MyPassword123!", savedUser.getPassword());
    }
    @Test
    void registerUserShouldRejectDuplicateEmail() {
    when(userRepository.existsByEmail("maria@email.com"))
            .thenReturn(true);

    assertThrows(IllegalArgumentException.class, () -> {
        userService.registerUser(
                "maria",
                "maria@email.com",
                "MyPassword123!"
        );
    });

    verify(userRepository, never()).save(any(User.class));
    }
    @Test
    void registerUserShouldRejectDuplicateUsername() {
    when(userRepository.existsByEmail("maria@email.com"))
            .thenReturn(false);

    when(userRepository.existsByUsername("maria"))
            .thenReturn(true);

    assertThrows(IllegalArgumentException.class, () -> {
        userService.registerUser(
                "maria",
                "maria@email.com",
                "MyPassword123!"
        );
    });

    verify(userRepository, never()).save(any(User.class));
    }
}
