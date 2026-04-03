package org.example.career_company.mapper;

import org.example.career_company.dto.request.ProfileRequestDto;
import org.example.career_company.dto.response.ProfileResponseDto;
import org.example.career_company.entity.Profile;
import org.example.career_company.entity.User;
import org.springframework.stereotype.Component;

@Component
public class ProfileMapper {

    public static ProfileResponseDto toResponse(Profile profile) {
        ProfileResponseDto profileResponseDto = new ProfileResponseDto();
        profileResponseDto.setId(profile.getId());
        profileResponseDto.setCity(profile.getCity());
        profileResponseDto.setCountry(profile.getCountry());
        profileResponseDto.setEducation(profile.getEducation());
        profileResponseDto.setAboutMe(profile.getAboutMe());
        profileResponseDto.setSkills(profile.getSkills());
        profileResponseDto.setUsername(profile.getUser().getUsername());
        profileResponseDto.setEmail(profile.getUser().getEmail());
        return profileResponseDto;
    }

    public static Profile toEntity(ProfileRequestDto dto, User user) {
        Profile profile = new Profile();
        profile.setCity(dto.getCity());
        profile.setCountry(dto.getCountry());
        profile.setEducation(dto.getEducation());
        profile.setAboutMe(dto.getAboutMe());
        profile.setSkills(dto.getSkills());
        profile.setUser(user);
        return profile;
    }
}

