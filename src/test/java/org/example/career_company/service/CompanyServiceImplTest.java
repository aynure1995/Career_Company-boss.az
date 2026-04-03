package org.example.career_company.service;



import org.example.career_company.dto.request.CompanyRequestDto;
import org.example.career_company.dto.response.CompanyResponseDto;
import org.example.career_company.dto.response.JobVacancyResponseDto;
import org.example.career_company.entity.Company;
import org.example.career_company.entity.JobVacancy;
import org.example.career_company.repository.CompanyRepository;
import org.example.career_company.repository.JobVacancyRepository;
import org.example.career_company.service.concrete.CompanyServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CompanyServiceImplTest {

    @Mock
    private CompanyRepository companyRepository;

    @Mock
    private JobVacancyRepository jobVacancyRepository;

    @InjectMocks
    private CompanyServiceImpl companyService;

    private Company company;
    private CompanyRequestDto requestDto;

    @BeforeEach
    void setUp() {
        company = new Company();
        company.setId(1L);
        company.setName("Test Company");
        company.setLocation("Baku");

        requestDto = new CompanyRequestDto();
        requestDto.setName("Test Company");
        requestDto.setLocation("Baku");
    }

    @Test
    @DisplayName("Should create company successfully")
    void createCompany_Success() {
        // Given
        when(companyRepository.save(any(Company.class))).thenReturn(company);

        // Act
        CompanyResponseDto result = companyService.createCompany(requestDto);

        // Assert
        assertNotNull(result);
        assertEquals("Test Company", result.getName());
        verify(companyRepository, times(1)).save(any());
    }

    @Test
    @DisplayName("Should get all companies successfully")
    void getAllCompanies_Success() {
        // Given
        when(companyRepository.findAll()).thenReturn(List.of(company));

        // Act
        List<CompanyResponseDto> result = companyService.getAllCompanies();

        // Assert
        assertEquals(1, result.size());
        verify(companyRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("Should get company by ID successfully")
    void getCompanyById_Success() {
        // Given
        when(companyRepository.findById(1L)).thenReturn(Optional.of(company));

        // Act
        CompanyResponseDto result = companyService.getCompanyById(1L);

        // Assert
        assertEquals(1L, result.getId());
        assertEquals("Test Company", result.getName());
    }

    @Test
    @DisplayName("Should throw exception when company not found by ID")
    void getCompanyById_NotFound_ThrowsException() {
        // Given
        when(companyRepository.findById(99L)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(RuntimeException.class, () -> companyService.getCompanyById(99L));
    }

    @Test
    @DisplayName("Should update company successfully")
    void updateCompany_Success() {
        // Given
        when(companyRepository.findById(1L)).thenReturn(Optional.of(company));
        when(companyRepository.save(any(Company.class))).thenReturn(company);

        // Act
        CompanyResponseDto result = companyService.updateCompany(1L, requestDto);

        // Assert
        assertNotNull(result);
        verify(companyRepository, times(1)).save(any());
    }

    @Test
    @DisplayName("Should get companies with pagination")
    void getAllCompaniesPaged_Success() {
        // Given
        Pageable pageable = PageRequest.of(0, 10);
        Page<Company> companyPage = new PageImpl<>(List.of(company));
        when(companyRepository.findAll(pageable)).thenReturn(companyPage);

        // Act
        Page<CompanyResponseDto> result = companyService.getAllCompanies(pageable);

        // Assert
        assertEquals(1, result.getTotalElements());
        verify(companyRepository, times(1)).findAll(pageable);
    }

    @Test
    @DisplayName("Should get vacancies by company ID")
    void getVacanciesByCompany_Success() {
        // Given
        Long companyId = 1L;
        JobVacancy vacancy = new JobVacancy();
        vacancy.setId(10L);
        when(jobVacancyRepository.findByCompanyId(companyId)).thenReturn(List.of(vacancy));

        // Act
        List<JobVacancyResponseDto> result = companyService.getVacanciesByCompany(companyId);

        // Assert
        assertFalse(result.isEmpty());
        verify(jobVacancyRepository, times(1)).findByCompanyId(companyId);
    }

    @Test
    @DisplayName("Should delete company successfully")
    void deleteCompany_Success() {
        // Given
        Long id = 1L;
        doNothing().when(companyRepository).deleteById(id);

        // Act
        companyService.deleteCompany(id);

        // Assert
        verify(companyRepository, times(1)).deleteById(id);
    }
}
