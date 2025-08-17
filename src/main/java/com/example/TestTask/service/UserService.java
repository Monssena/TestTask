package com.example.TestTask.service;

import com.example.TestTask.dto.UserRequest;
import com.example.TestTask.dto.UserResponse;
import com.example.TestTask.entity.Role;
import com.example.TestTask.entity.User;
import com.example.TestTask.exception.NotFoundException;
import com.example.TestTask.repository.RoleRepository;
import com.example.TestTask.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;

    @Transactional
    @CachePut(value = "users", key = "#result.id")
    public UserResponse createUser(UserRequest request) {
        Role role = new Role();
        role.setRoleName(request.roleName());
        roleRepository.save(role);

        User user = new User();
        user.setFio(request.fio());
        user.setPhoneNumber(request.phoneNumber());
        user.setAvatar(request.avatar());
        user.setRole(role);
        User savedUser = userRepository.save(user);
        return mapToResponse(savedUser);
    }

    @Cacheable(value = "users", key = "#id")
    public UserResponse getUser(UUID id) {
        return userRepository.findById(id)
                .map(this::mapToResponse)
                .orElseThrow(() -> new NotFoundException("User not found"));
    }

    @Transactional
    @CachePut(value = "users", key = "#id")
    public UserResponse updateUser(UUID id, UserRequest request) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("User not found"));

        Role role = new Role();
        role.setRoleName(request.roleName());
        roleRepository.save(role);

        user.setFio(request.fio());
        user.setPhoneNumber(request.phoneNumber());
        user.setAvatar(request.avatar());
        user.setRole(role);

        return mapToResponse(userRepository.save(user));
    }

    @Transactional
    @CacheEvict(value = "users", key = "#id")
    public void deleteUser(UUID id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("User not found"));
        Role role = user.getRole();
        userRepository.delete(user);
        roleRepository.delete(role);
    }

    private UserResponse mapToResponse(User user) {
        return new UserResponse(
                user.getId(),
                user.getFio(),
                user.getPhoneNumber(),
                user.getAvatar(),
                user.getRole().getRoleName()
        );
    }
}

