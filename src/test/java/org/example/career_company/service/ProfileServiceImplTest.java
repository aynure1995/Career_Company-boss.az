package org.example.career_company.service;



import org.example.career_company.dto.request.ProfileRequestDto;
import org.example.career_company.dto.response.ProfileResponseDto;
import org.example.career_company.entity.Profile;
import org.example.career_company.entity.User;
import org.example.career_company.repository.ProfileRepository;
import org.example.career_company.repository.UserRepository;
import org.example.career_company.service.concrete.ProfileServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProfileServiceImplTest {

    @Mock
    private ProfileRepository profileRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private ProfileServiceImpl profileService;

    private User user;
    private Profile profile;
    private ProfileRequestDto requestDto;

    @BeforeEach
    void setUp() {
        user = new User();
        user.setId(1L);
        user.setUsername("testuser");

        profile = new Profile();
        profile.setId(10L);
        profile.setUser(user);
        profile.setCity("Baku");

        requestDto = new ProfileRequestDto();
        requestDto.setCity("Baku");
        requestDto.setCountry("Azerbaijan");
    }

    @Test
    @DisplayName("Should create profile successfully")
    void createProfile_Success() {
        // Given
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(profileRepository.save(any(Profile.class))).thenReturn(profile);

        // Act
        ProfileResponseDto result = profileService.createProfile(1L, requestDto);

        // Assert
        assertNotNull(result);
        assertEquals("Baku", result.getCity());
        verify(userRepository, times(1)).findById(1L);
        verify(profileRepository, times(1)).save(any());
    }

    @Test
    @DisplayName("Should throw exception when user not found during profile creation")
    void createProfile_UserNotFound_ThrowsException() {
        // Given
        when(userRepository.findById(99L)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(RuntimeException.class, () -> profileService.createProfile(99L, requestDto));
        verify(profileRepository, never()).save(any());
    }

    @Test
    @DisplayName("Should get profile by ID successfully")
    void getProfileById_Success() {
        // Given
        when(profileRepository.findById(10L)).thenReturn(Optional.of(profile));

        // Act
        ProfileResponseDto result = profileService.getProfileById(10L);

        // Assert
        assertNotNull(result);
        assertEquals(10L, result.getId());
    }

    @Test
    @DisplayName("Should get profile by user ID successfully")
    void getProfileByUserId_Success() {
        // Given
        when(profileRepository.findByUserId(1L)).thenReturn(Optional.of(profile));

        // Act
        ProfileResponseDto result = profileService.getProfileByUserId(1L);

        // Assert
        assertNotNull(result);
        verify(profileRepository, times(1)).findByUserId(1L);
    }

    @Test
    @DisplayName("Should update profile successfully")
    void updateProfile_Success() {
        // Given
        when(profileRepository.findById(10L)).thenReturn(Optional.of(profile));
        when(profileRepository.save(any(Profile.class))).thenReturn(profile);

        // Act
        ProfileResponseDto result = profileService.updateProfile(10L, requestDto);

        // Assert
        assertNotNull(result);
        verify(profileRepository).save(argThat(p -> p.getCity().equals("Baku")));
    }

    @Test
    @DisplayName("Should delete profile successfully")
    void deleteProfile_Success() {
        // Given
        Long id = 10L;
        doNothing().when(profileRepository).deleteById(id);

        // Act
        profileService.deleteProfile(id);

        // Assert
        verify(profileRepository, times(1)).deleteById(id);
    }
}
