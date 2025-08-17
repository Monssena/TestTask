package com.example.TestTask.controller;

import com.example.TestTask.dto.UserRequest;
import com.example.TestTask.dto.UserResponse;
import com.example.TestTask.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/createNewUser")
    public ResponseEntity<UserResponse> createUser(@Valid @RequestBody UserRequest request) {
        return ResponseEntity.ok(userService.createUser(request));
    }

    @GetMapping("/users/{userID}")
    public ResponseEntity<UserResponse> getUser(@PathVariable UUID userID) {
        return ResponseEntity.ok(userService.getUser(userID));
    }

    @PutMapping("/userDetailsUpdate/{userID}")
    public ResponseEntity<UserResponse> updateUser(@PathVariable UUID userID,
                                                   @Valid @RequestBody UserRequest request) {
        return ResponseEntity.ok(userService.updateUser(userID, request));
    }

    @DeleteMapping("/users/{userID}")
    public ResponseEntity<Void> deleteUser(@PathVariable  UUID userID) {
        userService.deleteUser(userID);
        return ResponseEntity.noContent().build();
    }
}
