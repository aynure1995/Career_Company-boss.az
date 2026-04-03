package org.example.career_company.controller;


import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.example.career_company.service.abstrac.UserService;
import org.example.career_company.dto.request.UserRequestDto;
import org.example.career_company.dto.response.BaseResponseDto;
import org.example.career_company.dto.response.UserResponseDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
@Slf4j
@Tag(name = "Users", description = "User operations")
public class UserController {

    private final UserService userService;


    public UserController(UserService userService) {
        this.userService = userService;
    }

    @Operation(summary = "Create a new user")
    @PostMapping
    public ResponseEntity<BaseResponseDto<UserResponseDto>> createUser(
            @Valid @RequestBody UserRequestDto dto) {

        log.info("Yeni istifadəçi qeydiyyatı: {}", dto.getEmail());
        UserResponseDto result = userService.createUser(dto);

        BaseResponseDto<UserResponseDto> response = new BaseResponseDto<>();
        response.setSuccess(true);
        response.setMessage("User successfully created");
        response.setData(result);
        response.setTimestamp(LocalDateTime.now());

        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get all users")
    @GetMapping
    public ResponseEntity<BaseResponseDto<List<UserResponseDto>>> getAllUsers() {
        log.info("Bütün istifadəçilər siyahısı sorğulanır");
        List<UserResponseDto> result = userService.getAllUsers();

        BaseResponseDto<List<UserResponseDto>> response = new BaseResponseDto<>();
        response.setSuccess(true);
        response.setMessage("All users fetched successfully");
        response.setData(result);
        response.setTimestamp(LocalDateTime.now());

        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get user by ID")
    @GetMapping("/{id}")
    public ResponseEntity<BaseResponseDto<UserResponseDto>> getUserById(@PathVariable Long id) {
        log.info("İstifadəçi sorğulanır, ID: {}", id);
        UserResponseDto result = userService.getUserById(id);

        BaseResponseDto<UserResponseDto> response = new BaseResponseDto<>();
        response.setSuccess(true);
        response.setMessage("User found");
        response.setData(result);
        response.setTimestamp(LocalDateTime.now());

        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Update user information")
    @PutMapping("/{id}")
    public ResponseEntity<BaseResponseDto<UserResponseDto>> updateUser(
            @PathVariable Long id,
            @Valid @RequestBody UserRequestDto dto) {

        log.info("İstifadəçi məlumatları yenilənir, ID: {}", id);
        UserResponseDto result = userService.updateUser(id, dto);

        BaseResponseDto<UserResponseDto> response = new BaseResponseDto<>();
        response.setSuccess(true);
        response.setMessage("User successfully updated");
        response.setData(result);
        response.setTimestamp(LocalDateTime.now());

        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Delete user")
    @DeleteMapping("/{id}")
    public ResponseEntity<BaseResponseDto<Void>> deleteUser(@PathVariable Long id) {
        log.warn("İstifadəçi silinir, ID: {}", id);
        userService.deleteUser(id);

        BaseResponseDto<Void> response = new BaseResponseDto<>();
        response.setSuccess(true);
        response.setMessage("User successfully deleted");
        response.setTimestamp(LocalDateTime.now());

        return ResponseEntity.ok(response);
    }
}
