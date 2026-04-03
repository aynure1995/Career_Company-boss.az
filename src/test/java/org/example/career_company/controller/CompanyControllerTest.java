package org.example.career_company.controller;



import org.example.career_company.dto.request.CompanyRequestDto;
import org.example.career_company.dto.response.BaseResponseDto;
import org.example.career_company.dto.response.CompanyResponseDto;
import org.example.career_company.dto.response.JobVacancyResponseDto;
import org.example.career_company.service.abstrac.CompanyService;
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
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CompanyControllerTest {

    @Mock
    private CompanyService companyService;

    @InjectMocks
    private CompanyController companyController;

    @Test
    @DisplayName("Should create company successfully")
    void createCompany_Success() {
        // Given
        CompanyRequestDto requestDto = new CompanyRequestDto();
        requestDto.setName("Global Soft");

        CompanyResponseDto responseDto = new CompanyResponseDto();
        responseDto.setName("Global Soft");

        when(companyService.createCompany(any())).thenReturn(responseDto);

        // Act
        ResponseEntity<BaseResponseDto<CompanyResponseDto>> response = companyController.createCompany(requestDto);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("Company successfully created", response.getBody().getMessage());
        assertEquals("Global Soft", response.getBody().getData().getName());
    }

    @Test
    @DisplayName("Should get all companies successfully")
    void getAllCompanies_Success() {
        // Given
        when(companyService.getAllCompanies()).thenReturn(List.of(new CompanyResponseDto()));

        // Act
        ResponseEntity<BaseResponseDto<List<CompanyResponseDto>>> response = companyController.getAllCompanies();

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertFalse(response.getBody().getData().isEmpty());
    }

    @Test
    @DisplayName("Should get companies paged successfully")
    void getAllCompaniesPaged_Success() {
        // Given
        int page = 0, size = 10;
        Page<CompanyResponseDto> companyPage = new PageImpl<>(List.of(new CompanyResponseDto()));
        when(companyService.getAllCompanies(any())).thenReturn(companyPage);

        // Act
        ResponseEntity<BaseResponseDto<Page<CompanyResponseDto>>> response =
                companyController.getAllCompaniesPaged(page, size);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(1, response.getBody().getData().getTotalElements());
        verify(companyService, times(1)).getAllCompanies(any());
    }

    @Test
    @DisplayName("Should get vacancies by company ID")
    void getVacanciesByCompany_Success() {
        // Given
        Long companyId = 1L;
        when(companyService.getVacanciesByCompany(companyId)).thenReturn(List.of(new JobVacancyResponseDto()));

        // Act
        ResponseEntity<BaseResponseDto<List<JobVacancyResponseDto>>> response =
                companyController.getVacanciesByCompany(companyId);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody().getData());
        assertEquals("Vacancies for company fetched", response.getBody().getMessage());
    }

    @Test
    @DisplayName("Should delete company successfully")
    void deleteCompany_Success() {
        // Given
        Long id = 1L;
        doNothing().when(companyService).deleteCompany(id);

        // Act
        ResponseEntity<BaseResponseDto<Void>> response = companyController.deleteCompany(id);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertTrue(response.getBody().isSuccess());
        verify(companyService, times(1)).deleteCompany(id);
    }

    @Test
    @DisplayName("Should throw exception when company ID not found")
    void getCompanyById_NotFound_Exception() {
        // Given
        Long id = 500L;
        when(companyService.getCompanyById(id)).thenThrow(new RuntimeException("Company not found"));

        // Act & Assert
        assertThrows(RuntimeException.class, () -> companyController.getCompanyById(id));
    }
}
