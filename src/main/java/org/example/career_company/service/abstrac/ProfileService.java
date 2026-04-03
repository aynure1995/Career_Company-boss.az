package org.example.career_company.service.abstrac;

import org.example.career_company.dto.request.ProfileRequestDto;
import org.example.career_company.dto.response.ProfileResponseDto;
import org.springframework.stereotype.Service;

@Service
public interface ProfileService {
    ProfileResponseDto createProfile(Long userId, ProfileRequestDto dto);

    ProfileResponseDto getProfileById(Long id);

    ProfileResponseDto getProfileByUserId(Long userId);

    ProfileResponseDto updateProfile(Long id, ProfileRequestDto dto);

    void deleteProfile(Long id);
}