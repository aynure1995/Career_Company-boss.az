package org.example.career_company.service;


import org.example.career_company.dto.request.JobVacancyRequestDto;
import org.example.career_company.dto.response.JobVacancyResponseDto;
import org.example.career_company.entity.Company;
import org.example.career_company.entity.JobVacancy;
import org.example.career_company.repository.CompanyRepository;
import org.example.career_company.repository.JobVacancyRepository;
import org.example.career_company.service.concrete.JobVacancyServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class JobVacancyServiceImplTest {

    @Mock
    private JobVacancyRepository jobVacancyRepository;

    @Mock
    private CompanyRepository companyRepository;

    @InjectMocks
    private JobVacancyServiceImpl jobVacancyService;

    private JobVacancy vacancy;
    private Company company;
    private JobVacancyRequestDto requestDto;

    @BeforeEach
    void setUp() {
        company = new Company();
        company.setId(1L);
        company.setName("Test Corp");

        vacancy = new JobVacancy();
        vacancy.setId(10L);
        vacancy.setTitle("Java Developer");
        vacancy.setCompany(company);

        requestDto = new JobVacancyRequestDto();
        requestDto.setTitle("Java Developer");
        requestDto.setLocation("Baku");
        requestDto.setSalary(2000.0);
    }

    @Test
    @DisplayName("Should create vacancy successfully")
    void createVacancy_Success() {
        // Given
        when(companyRepository.findById(1L)).thenReturn(Optional.of(company));
        when(jobVacancyRepository.save(any(JobVacancy.class))).thenReturn(vacancy);

        // Act
        JobVacancyResponseDto result = jobVacancyService.createVacancy(1L, requestDto);

        // Assert
        assertNotNull(result);
        assertEquals("Java Developer", result.getTitle());
        verify(jobVacancyRepository, times(1)).save(any());
    }

    @Test
    @DisplayName("Should throw exception when company not found for vacancy")
    void createVacancy_CompanyNotFound_ThrowsException() {
        // Given
        when(companyRepository.findById(99L)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(RuntimeException.class, () -> jobVacancyService.createVacancy(99L, requestDto));
    }

    @Test
    @DisplayName("Should return all vacancies")
    void getAllVacancies_Success() {
        // Given
        when(jobVacancyRepository.findAll()).thenReturn(List.of(vacancy));

        // Act
        List<JobVacancyResponseDto> result = jobVacancyService.getAllVacancies();

        // Assert
        assertEquals(1, result.size());
        verify(jobVacancyRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("Should search vacancies with specification and pagination")
    void searchVacancies_Success() {
        // Given
        String title = "Java";
        String location = "Baku";
        Double minSalary = 1500.0;
        int page = 0;
        int size = 10;

        Page<JobVacancy> vacancyPage = new PageImpl<>(List.of(vacancy));

        // Specification axtarışı üçün findAll(Specification, Pageable) mock edilir
        when(jobVacancyRepository.findAll(any(Specification.class), any(Pageable.class)))
                .thenReturn(vacancyPage);

        // Act
        Page<JobVacancyResponseDto> result = jobVacancyService.searchVacancies(title, location, minSalary, page, size);

        // Assert
        assertNotNull(result);
        assertEquals(1, result.getTotalElements());
        assertEquals("Java Developer", result.getContent().get(0).getTitle());
        verify(jobVacancyRepository, times(1)).findAll(any(Specification.class), any(Pageable.class));
    }

    @Test
    @DisplayName("Should update vacancy details")
    void updateVacancy_Success() {
        // Given
        when(jobVacancyRepository.findById(10L)).thenReturn(Optional.of(vacancy));
        when(jobVacancyRepository.save(any(JobVacancy.class))).thenReturn(vacancy);

        // Act
        JobVacancyResponseDto result = jobVacancyService.updateVacancy(10L, requestDto);

        // Assert
        assertNotNull(result);
        verify(jobVacancyRepository).save(vacancy);
    }

    @Test
    @DisplayName("Should delete vacancy by ID")
    void deleteVacancy_Success() {
        // Given
        Long id = 10L;
        doNothing().when(jobVacancyRepository).deleteById(id);

        // Act
        jobVacancyService.deleteVacancy(id);

        // Assert
        verify(jobVacancyRepository, times(1)).deleteById(id);
    }
}
