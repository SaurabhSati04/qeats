package com.qsp.qeats.controller;

import com.qsp.qeats.dto.UserResponse;
import com.qsp.qeats.entity.User;
import com.qsp.qeats.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
//@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/api/users")
    public ResponseEntity<String> saveUser(@RequestBody User user) {
        UserResponse response = userService.saveUser(user);
        return ResponseEntity.ok("User saved successfully with id: " + response.getId());
    }

    @GetMapping("/api/users/{id}")
    public ResponseEntity<UserResponse> findUserById(@PathVariable Integer id) {
        UserResponse response = userService.findUserById(id);
        return ResponseEntity.ok(response);
    }
    @GetMapping("/api/users/details")
    public ResponseEntity<List<UserResponse>> findAllUsers() {
        return ResponseEntity.ok(userService.findAllUsers());
    }

    @DeleteMapping("/api/users/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Integer id) {
        return ResponseEntity.ok(userService.deleteUser(id));
    }

    @PutMapping("/api/users/{id}")
    public ResponseEntity<UserResponse> updateUserEmail(@PathVariable Integer id,
                                                        @RequestParam String email) {
        return ResponseEntity.ok(userService.updateUserEmail(id, email));
    }

}
