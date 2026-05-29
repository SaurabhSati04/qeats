package com.qsp.qeats.service;

import com.qsp.qeats.dto.UserResponse;
import com.qsp.qeats.entity.Role;
import com.qsp.qeats.entity.User;
import com.qsp.qeats.exception.UserAlreadyExistsException;
import com.qsp.qeats.exception.UserNotFoundException;
import com.qsp.qeats.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // Save User
    public UserResponse saveUser(User user) {
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new UserAlreadyExistsException("User already exists with email: " + user.getEmail());
        }
        if (user.getRole() == null) {
            user.setRole(Role.USER);
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        User savedUser = userRepository.save(user);
        return new UserResponse(savedUser);
    }

    // Find User by Id
    public UserResponse findUserById(Integer id) {
        Optional<User> user = userRepository.findById(id);
        User u = user.orElseThrow(() -> new RuntimeException("User not found with id: " + id));
        return new UserResponse(u);
    }

    // Find All Users
    public List<UserResponse> findAllUsers() {
        List<User> users = userRepository.findAll();
        if (users.isEmpty())
            throw new UserNotFoundException("No users found");
        return users.stream()
                .map(UserResponse::new)
                .collect(Collectors.toList());
    }

    // Delete User
    public String deleteUser(Integer id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found with id: " + id));
        userRepository.delete(user);
        return "User deleted successfully with id: " + id;
    }

    // Update User Email
    public UserResponse updateUserEmail(Integer id, String email) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found with id: " + id));
        user.setEmail(email);
        User updatedUser = userRepository.save(user);
        return new UserResponse(updatedUser);
    }
}
