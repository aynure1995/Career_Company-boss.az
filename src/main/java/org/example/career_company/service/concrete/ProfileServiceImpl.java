package org.example.career_company.service.concrete;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.career_company.service.abstrac.ProfileService;
import org.example.career_company.dto.request.ProfileRequestDto;
import org.example.career_company.dto.response.ProfileResponseDto;
import org.example.career_company.mapper.ProfileMapper;
import org.example.career_company.entity.Profile;
import org.example.career_company.entity.User;
import org.example.career_company.repository.ProfileRepository;
import org.example.career_company.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProfileServiceImpl implements ProfileService {

    private final ProfileRepository profileRepository;
    private final UserRepository userRepository;

    @Override
    public ProfileResponseDto createProfile(Long userId, ProfileRequestDto dto) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> {
                    log.error("User not found: {}", userId);
                    return new RuntimeException("User not found!");
                });

        Profile profile = ProfileMapper.toEntity(dto, user);
        Profile saved = profileRepository.save(profile);

        log.info("New profile created: {}", saved.getId());
        return ProfileMapper.toResponse(saved);
    }

    @Override
    public ProfileResponseDto getProfileById(Long id) {
        log.info("Profile is being searched by id: {}", id);
        Profile profile = profileRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Profile not found: {}", id);
                    return new RuntimeException("Profile not found!");
                });
        return ProfileMapper.toResponse(profile);
    }

    @Override
    public ProfileResponseDto getProfileByUserId(Long userId) {
        log.info("Profile is being searched for user: {}", userId);
        Profile profile = profileRepository.findByUserId(userId)
                .orElseThrow(() -> {
                    log.error("Profile not found for userId = {}", userId);
                    return new RuntimeException("Profile not found!");
                });
        return ProfileMapper.toResponse(profile);
    }

    @Override
    public ProfileResponseDto updateProfile(Long id, ProfileRequestDto dto) {
        log.info("Profile is being updated: {}", id);
        Profile existing = profileRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Profile not found!"));

        existing.setCity(dto.getCity());
        existing.setCountry(dto.getCountry());
        existing.setEducation(dto.getEducation());
        existing.setAboutMe(dto.getAboutMe());
        existing.setSkills(dto.getSkills());

        Profile saved = profileRepository.save(existing);
        log.info("Profile updated successfully: {}", saved.getId());
        return ProfileMapper.toResponse(saved);
    }

    @Override
    public void deleteProfile(Long id) {
        log.warn("Profile is being deleted: {}", id);
        profileRepository.deleteById(id);
    }
}