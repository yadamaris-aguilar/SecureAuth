package com.yadamaris.secureauth.service;

import org.springframework.stereotype.Service;
import com.yadamaris.secureauth.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import com.yadamaris.secureauth.model.User;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public boolean emailExists(String email){
        return userRepository.existsByEmail(email);
    }

    public boolean usernameExists(String username){
        return userRepository.existsByUsername(username);
    }

    private final BCryptPasswordEncoder passwordEncoder =
        new BCryptPasswordEncoder();

    public String hashPassword(String password){
        return passwordEncoder.encode(password);
    }

    public boolean checkPassword(String rawPassword, String hashedPassword){
        return passwordEncoder.matches(rawPassword, hashedPassword);
    }

    public User registerUser(String username, String email, String password) {
        if (emailExists(email)){
            throw new IllegalArgumentException("Email is already registered");
        }
        if (usernameExists(username)){
            throw new IllegalArgumentException("Username is already taken");
        }
        String hashedPassword = hashPassword(password);
        User newUser = new User(username, email, hashedPassword, "USER");
        return userRepository.save(newUser);
    }
    public User loginUser(String username, String password) {
    User user = userRepository.findByUsername(username)
            .orElseThrow(() -> new IllegalArgumentException("Invalid username or password"));

    if (!checkPassword(password, user.getPassword())) {
        throw new IllegalArgumentException("Invalid username or password");
    }

    return user;
}

} 
