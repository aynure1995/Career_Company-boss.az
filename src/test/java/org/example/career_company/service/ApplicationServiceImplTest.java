package org.example.career_company.service;



import org.example.career_company.entity.Application;
import org.example.career_company.entity.JobVacancy;
import org.example.career_company.entity.User;
import org.example.career_company.enums.ApplicationStatus;
import org.example.career_company.repository.ApplicationRepository;
import org.example.career_company.repository.JobVacancyRepository;
import org.example.career_company.repository.UserRepository;
import org.example.career_company.service.concrete.ApplicationServiceImpl;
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
class ApplicationServiceImplTest {

    @Mock
    private ApplicationRepository applicationRepository;

    @Mock
    private UserRepository userRepository;

    @Mock
    private JobVacancyRepository vacancyRepository;

    @InjectMocks
    private ApplicationServiceImpl applicationService;

    @Test
    @DisplayName("Should apply to job successfully")
    void applyToJob_Success() {
        // Given
        Long userId = 1L;
        Long vacancyId = 10L;

        when(applicationRepository.existsByUserIdAndVacancyId(userId, vacancyId)).thenReturn(false);
        when(userRepository.findById(userId)).thenReturn(Optional.of(new User()));
        when(vacancyRepository.findById(vacancyId)).thenReturn(Optional.of(new JobVacancy()));

        // Act
        String result = applicationService.applyToJob(userId, vacancyId);

        // Assert
        assertEquals("Müraciətiniz uğurla göndərildi!", result);
        verify(applicationRepository, times(1)).save(any(Application.class));
    }

    @Test
    @DisplayName("Should throw exception when user already applied")
    void applyToJob_AlreadyApplied_ThrowsException() {
        // Given
        Long userId = 1L;
        Long vacancyId = 10L;
        when(applicationRepository.existsByUserIdAndVacancyId(userId, vacancyId)).thenReturn(true);

        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> applicationService.applyToJob(userId, vacancyId));

        assertEquals("Siz artıq bu vakansiyaya müraciət etmisiniz!", exception.getMessage());
        verify(applicationRepository, never()).save(any());
    }

    @Test
    @DisplayName("Should throw exception when vacancy not found")
    void applyToJob_VacancyNotFound_ThrowsException() {
        // Given
        Long userId = 1L;
        Long vacancyId = 99L;
        when(applicationRepository.existsByUserIdAndVacancyId(userId, vacancyId)).thenReturn(false);
        when(userRepository.findById(userId)).thenReturn(Optional.of(new User()));
        when(vacancyRepository.findById(vacancyId)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(RuntimeException.class, () -> applicationService.applyToJob(userId, vacancyId));
    }

    @Test
    @DisplayName("Should update application status successfully")
    void updateStatus_Success() {
        // Given
        Long appId = 1L;
        ApplicationStatus newStatus = ApplicationStatus.ACCEPTED;
        Application application = new Application();
        application.setId(appId);
        application.setStatus(ApplicationStatus.PENDING);

        when(applicationRepository.findById(appId)).thenReturn(Optional.of(application));

        // Act
        applicationService.updateStatus(appId, newStatus);

        // Assert
        assertEquals(ApplicationStatus.ACCEPTED, application.getStatus());
        verify(applicationRepository, times(1)).save(application);
    }
}
