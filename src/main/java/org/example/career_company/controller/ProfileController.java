package org.example.career_company.controller;


import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.example.career_company.service.abstrac.ProfileService;
import org.example.career_company.dto.request.ProfileRequestDto;
import org.example.career_company.dto.response.BaseResponseDto;
import org.example.career_company.dto.response.ProfileResponseDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/v1/profiles")
@Slf4j
@Tag(name = "Profiles", description = "User profile operations")
public class ProfileController {

    private final ProfileService profileService;


    public ProfileController(ProfileService profileService) {
        this.profileService = profileService;
    }

    @Operation(summary = "Create a new profile")
    @PostMapping("/user/{userId}")
    public ResponseEntity<BaseResponseDto<ProfileResponseDto>> createProfile(
            @PathVariable Long userId,
            @Valid @RequestBody ProfileRequestDto dto) {

        log.info("Yeni profil yaradılır. İstifadəçi ID: {}", userId);
        ProfileResponseDto result = profileService.createProfile(userId, dto);

        BaseResponseDto<ProfileResponseDto> response = new BaseResponseDto<>();
        response.setSuccess(true);
        response.setMessage("Profile successfully created");
        response.setData(result);
        response.setTimestamp(LocalDateTime.now());

        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get profile by ID")
    @GetMapping("/{id}")
    public ResponseEntity<BaseResponseDto<ProfileResponseDto>> getProfileById(@PathVariable Long id) {
        log.info("Profil sorğulanır, ID: {}", id);
        ProfileResponseDto result = profileService.getProfileById(id);

        BaseResponseDto<ProfileResponseDto> response = new BaseResponseDto<>();
        response.setSuccess(true);
        response.setMessage("Profile found");
        response.setData(result);
        response.setTimestamp(LocalDateTime.now());

        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get profile by user ID")
    @GetMapping("/user/{userId}")
    public ResponseEntity<BaseResponseDto<ProfileResponseDto>> getProfileByUserId(@PathVariable Long userId) {
        log.info("İstifadəçi üçün profil sorğulanır, User ID: {}", userId);
        ProfileResponseDto result = profileService.getProfileByUserId(userId);

        BaseResponseDto<ProfileResponseDto> response = new BaseResponseDto<>();
        response.setSuccess(true);
        response.setMessage("Profile fetched successfully for user");
        response.setData(result);
        response.setTimestamp(LocalDateTime.now());

        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Update profile")
    @PutMapping("/{id}")
    public ResponseEntity<BaseResponseDto<ProfileResponseDto>> updateProfile(
            @PathVariable Long id,
            @Valid @RequestBody ProfileRequestDto dto) {

        log.info("Profil yenilənir, ID: {}", id);
        ProfileResponseDto result = profileService.updateProfile(id, dto);

        BaseResponseDto<ProfileResponseDto> response = new BaseResponseDto<>();
        response.setSuccess(true);
        response.setMessage("Profile successfully updated");
        response.setData(result);
        response.setTimestamp(LocalDateTime.now());

        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Delete profile")
    @DeleteMapping("/{id}")
    public ResponseEntity<BaseResponseDto<Void>> deleteProfile(@PathVariable Long id) {
        log.warn("Profil silinir, ID: {}", id);
        profileService.deleteProfile(id);

        BaseResponseDto<Void> response = new BaseResponseDto<>();
        response.setSuccess(true);
        response.setMessage("Profile successfully deleted");
        response.setTimestamp(LocalDateTime.now());

        return ResponseEntity.ok(response);
    }
}
