package org.example.career_company.controller;


import org.example.career_company.dto.request.ProfileRequestDto;
import org.example.career_company.dto.response.BaseResponseDto;
import org.example.career_company.dto.response.ProfileResponseDto;
import org.example.career_company.service.abstrac.ProfileService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProfileControllerTest {

    @Mock
    private ProfileService profileService;

    @InjectMocks
    private ProfileController profileController;

    @Test
    @DisplayName("Should create profile successfully")
    void createProfile_Success() {
        // Given
        Long userId = 1L;
        ProfileRequestDto requestDto = new ProfileRequestDto();
        requestDto.setCity("Baku");

        ProfileResponseDto responseDto = new ProfileResponseDto();
        responseDto.setCity("Baku");

        when(profileService.createProfile(eq(userId), any(ProfileRequestDto.class))).thenReturn(responseDto);

        // Act
        ResponseEntity<BaseResponseDto<ProfileResponseDto>> response =
                profileController.createProfile(userId, requestDto);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertTrue(response.getBody().isSuccess());
        assertEquals("Profile successfully created", response.getBody().getMessage());
        assertEquals("Baku", response.getBody().getData().getCity());
        verify(profileService, times(1)).createProfile(eq(userId), any());
    }

    @Test
    @DisplayName("Should get profile by ID successfully")
    void getProfileById_Success() {
        // Given
        Long profileId = 10L;
        ProfileResponseDto responseDto = new ProfileResponseDto();
        responseDto.setId(profileId);

        when(profileService.getProfileById(profileId)).thenReturn(responseDto);

        // Act
        ResponseEntity<BaseResponseDto<ProfileResponseDto>> response =
                profileController.getProfileById(profileId);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(profileId, response.getBody().getData().getId());
        assertEquals("Profile found", response.getBody().getMessage());
    }

    @Test
    @DisplayName("Should get profile by user ID successfully")
    void getProfileByUserId_Success() {
        // Given
        Long userId = 1L;
        ProfileResponseDto responseDto = new ProfileResponseDto();
        when(profileService.getProfileByUserId(userId)).thenReturn(responseDto);

        // Act
        ResponseEntity<BaseResponseDto<ProfileResponseDto>> response =
                profileController.getProfileByUserId(userId);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("Profile fetched successfully for user", response.getBody().getMessage());
        verify(profileService, times(1)).getProfileByUserId(userId);
    }

    @Test
    @DisplayName("Should update profile successfully")
    void updateProfile_Success() {
        // Given
        Long profileId = 10L;
        ProfileRequestDto updateDto = new ProfileRequestDto();
        updateDto.setAboutMe("Updated Info");

        ProfileResponseDto responseDto = new ProfileResponseDto();
        responseDto.setAboutMe("Updated Info");

        when(profileService.updateProfile(eq(profileId), any())).thenReturn(responseDto);

        // Act
        ResponseEntity<BaseResponseDto<ProfileResponseDto>> response =
                profileController.updateProfile(profileId, updateDto);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("Updated Info", response.getBody().getData().getAboutMe());
        assertEquals("Profile successfully updated", response.getBody().getMessage());
    }

    @Test
    @DisplayName("Should delete profile successfully")
    void deleteProfile_Success() {
        // Given
        Long profileId = 10L;
        doNothing().when(profileService).deleteProfile(profileId);

        // Act
        ResponseEntity<BaseResponseDto<Void>> response = profileController.deleteProfile(profileId);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertTrue(response.getBody().isSuccess());
        assertEquals("Profile successfully deleted", response.getBody().getMessage());
        verify(profileService, times(1)).deleteProfile(profileId);
    }

    @Test
    @DisplayName("Should throw exception when profile not found")
    void getProfileById_NotFound_Exception() {
        // Given
        Long id = 99L;
        when(profileService.getProfileById(id)).thenThrow(new RuntimeException("Profile not found"));

        // Act & Assert
        assertThrows(RuntimeException.class, () -> profileController.getProfileById(id));
    }
}
