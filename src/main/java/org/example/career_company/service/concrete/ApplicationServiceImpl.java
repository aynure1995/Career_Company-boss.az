package org.example.career_company.service.concrete;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.career_company.service.abstrac.ApplicationService;
import org.example.career_company.entity.Application;
import org.example.career_company.entity.JobVacancy;
import org.example.career_company.entity.User;
import org.example.career_company.enums.ApplicationStatus;
import org.example.career_company.repository.ApplicationRepository;
import org.example.career_company.repository.JobVacancyRepository;
import org.example.career_company.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Slf4j
public class ApplicationServiceImpl implements ApplicationService {

    private final ApplicationRepository applicationRepository;
    private final UserRepository userRepository;
    private final JobVacancyRepository vacancyRepository;

    @Transactional
    public String applyToJob(Long userId, Long vacancyId) {
        log.info("User {} is applying to vacancy {}", userId, vacancyId);


        if (applicationRepository.existsByUserIdAndVacancyId(userId, vacancyId)) {
            throw new RuntimeException("Siz artıq bu vakansiyaya müraciət etmisiniz!");
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("İstifadəçi tapılmadı!"));

        JobVacancy vacancy = vacancyRepository.findById(vacancyId)
                .orElseThrow(() -> new RuntimeException("Vakansiya tapılmadı!"));

        Application application = Application.builder()
                .user(user)
                .vacancy(vacancy)
                .appliedAt(LocalDateTime.now())
                .status(ApplicationStatus.PENDING)
                .build();

        applicationRepository.save(application);
        return "Müraciətiniz uğurla göndərildi!";
    }

    @Transactional
    public void updateStatus(Long applicationId, ApplicationStatus newStatus) {
        Application application = applicationRepository.findById(applicationId)
                .orElseThrow(() -> new RuntimeException("Müraciət tapılmadı!"));

        application.setStatus(newStatus);
        applicationRepository.save(application);
    }
}

