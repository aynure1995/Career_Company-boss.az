package org.example.career_company.controller;



import org.example.career_company.dto.request.ApplicationRequestDto;
import org.example.career_company.enums.ApplicationStatus;
import org.example.career_company.service.abstrac.ApplicationService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ApplicationControllerTest {

    @Mock
    private ApplicationService applicationService;

    @InjectMocks
    private ApplicationController applicationController;

    @Test
    @DisplayName("Should apply to job successfully")
    void applyToJob_Success() {
        // Given
        ApplicationRequestDto dto = new ApplicationRequestDto();
        dto.setUserId(1L);
        dto.setVacancyId(10L);

        String expectedMessage = "Müraciət uğurla tamamlandı";
        when(applicationService.applyToJob(1L, 10L)).thenReturn(expectedMessage);

        // Act
        ResponseEntity<String> response = applicationController.applyToJob(dto);

        // Assert
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(expectedMessage, response.getBody());
        verify(applicationService, times(1)).applyToJob(1L, 10L);
    }

    @Test
    @DisplayName("Should update application status successfully")
    void updateStatus_Success() {
        // Given
        Long appId = 1L;
        ApplicationStatus newStatus = ApplicationStatus.ACCEPTED;
        doNothing().when(applicationService).updateStatus(appId, newStatus);

        // Act
        ResponseEntity<Void> response = applicationController.updateStatus(appId, newStatus);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        verify(applicationService, times(1)).updateStatus(appId, newStatus);
    }

    @Test
    @DisplayName("Should throw exception when applying with non-existing user")
    void applyToJob_UserNotFound_Exception() {
        // Given
        ApplicationRequestDto dto = new ApplicationRequestDto();
        dto.setUserId(99L);
        dto.setVacancyId(1L);

        when(applicationService.applyToJob(99L, 1L))
                .thenThrow(new RuntimeException("User not found"));

        // Act & Assert
        Exception exception = assertThrows(RuntimeException.class, () ->
                applicationController.applyToJob(dto));

        assertEquals("User not found", exception.getMessage());
    }

    @Test
    @DisplayName("Should throw exception when application ID does not exist for status update")
    void updateStatus_NotFound_Exception() {
        // Given
        Long invalidId = 500L;
        ApplicationStatus status = ApplicationStatus.REJECTED;

        doThrow(new RuntimeException("Application not found"))
                .when(applicationService).updateStatus(invalidId, status);

        // Act & Assert
        assertThrows(RuntimeException.class, () ->
                applicationController.updateStatus(invalidId, status));
    }
}
