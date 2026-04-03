package org.example.career_company.controller;



import org.example.career_company.dto.request.JobVacancyRequestDto;
import org.example.career_company.dto.response.BaseResponseDto;
import org.example.career_company.dto.response.JobVacancyResponseDto;
import org.example.career_company.service.abstrac.JobVacancyService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class JobVacancyControllerTest {

    @Mock
    private JobVacancyService jobVacancyService;

    @InjectMocks
    private JobVacancyController jobVacancyController;

    @Test
    @DisplayName("Should create vacancy successfully")
    void createVacancy_Success() {
        // Given
        Long companyId = 1L;
        JobVacancyRequestDto requestDto = new JobVacancyRequestDto();
        requestDto.setTitle("Java Developer");

        JobVacancyResponseDto responseDto = new JobVacancyResponseDto();
        responseDto.setTitle("Java Developer");

        when(jobVacancyService.createVacancy(eq(companyId), any())).thenReturn(responseDto);

        // Act
        ResponseEntity<BaseResponseDto<JobVacancyResponseDto>> response =
                jobVacancyController.createVacancy(companyId, requestDto);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertTrue(response.getBody().isSuccess());
        assertEquals("Java Developer", response.getBody().getData().getTitle());
        assertEquals("Vacancy successfully created", response.getBody().getMessage());
    }

    @Test
    @DisplayName("Should get vacancies by company ID successfully")
    void getVacanciesByCompany_Success() {
        // Given
        Long companyId = 1L;
        when(jobVacancyService.getVacanciesByCompany(companyId))
                .thenReturn(List.of(new JobVacancyResponseDto()));

        // Act
        ResponseEntity<BaseResponseDto<List<JobVacancyResponseDto>>> response =
                jobVacancyController.getVacanciesByCompany(companyId);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertFalse(response.getBody().getData().isEmpty());
    }

    @Test
    @DisplayName("Should update vacancy successfully")
    void updateVacancy_Success() {
        // Given
        Long vacancyId = 1L;
        JobVacancyRequestDto updateDto = new JobVacancyRequestDto();
        updateDto.setTitle("Senior Java");

        JobVacancyResponseDto responseDto = new JobVacancyResponseDto();
        responseDto.setTitle("Senior Java");

        when(jobVacancyService.updateVacancy(eq(vacancyId), any())).thenReturn(responseDto);

        // Act
        ResponseEntity<BaseResponseDto<JobVacancyResponseDto>> response =
                jobVacancyController.updateVacancy(vacancyId, updateDto);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("Senior Java", response.getBody().getData().getTitle());
    }

    @Test
    @DisplayName("Should delete vacancy successfully")
    void deleteVacancy_Success() {
        // Given
        Long vacancyId = 1L;
        doNothing().when(jobVacancyService).deleteVacancy(vacancyId);

        // Act
        ResponseEntity<BaseResponseDto<Void>> response = jobVacancyController.deleteVacancy(vacancyId);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("Vacancy successfully deleted", response.getBody().getMessage());
        verify(jobVacancyService, times(1)).deleteVacancy(vacancyId);
    }

    @Test
    @DisplayName("Should search vacancies with pagination")
    void searchVacancies_Success() {
        // Given
        String title = "Java";
        String location = "Baku";
        Double salary = 2000.0;
        int page = 0;
        int size = 10;

        Page<JobVacancyResponseDto> vacancyPage = new PageImpl<>(List.of(new JobVacancyResponseDto()));

        when(jobVacancyService.searchVacancies(eq(title), eq(location), eq(salary), eq(page), eq(size)))
                .thenReturn(vacancyPage);

        // Act
        ResponseEntity<BaseResponseDto<Page<JobVacancyResponseDto>>> response =
                jobVacancyController.searchVacancies(title, location, salary, page, size);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody().getData());
        assertEquals(1, response.getBody().getData().getTotalElements());
        verify(jobVacancyService, times(1)).searchVacancies(title, location, salary, page, size);
    }

    @Test
    @DisplayName("Should throw exception when vacancy ID not found for update")
    void updateVacancy_NotFound_Exception() {
        // Given
        Long id = 99L;
        when(jobVacancyService.updateVacancy(eq(id), any()))
                .thenThrow(new RuntimeException("Vacancy not found"));

        // Act & Assert
        assertThrows(RuntimeException.class, () ->
                jobVacancyController.updateVacancy(id, new JobVacancyRequestDto()));
    }
}
