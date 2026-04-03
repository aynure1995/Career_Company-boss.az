package org.example.career_company.controller;



import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.career_company.dto.request.JobVacancyRequestDto;
import org.example.career_company.dto.response.BaseResponseDto;
import org.example.career_company.dto.response.JobVacancyResponseDto;
import org.example.career_company.service.abstrac.JobVacancyService;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/v1/vacancies")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Job Vacancies", description = "Job vacancy operations")
public class JobVacancyController {

    private final JobVacancyService jobVacancyService;

    @Operation(summary = "Create a new vacancy for a company")
    @PostMapping("/company/{companyId}")
    public ResponseEntity<BaseResponseDto<JobVacancyResponseDto>> createVacancy(
            @PathVariable Long companyId,
            @Valid @RequestBody JobVacancyRequestDto dto) {

        log.info("Yeni vakansiya yaradılır. Şirkət ID: {}", companyId);
        JobVacancyResponseDto result = jobVacancyService.createVacancy(companyId, dto);

        BaseResponseDto<JobVacancyResponseDto> response = new BaseResponseDto<>();
        response.setSuccess(true);
        response.setMessage("Vacancy successfully created");
        response.setData(result);
        response.setTimestamp(LocalDateTime.now());

        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get all vacancies")
    @GetMapping
    public ResponseEntity<BaseResponseDto<List<JobVacancyResponseDto>>> getAllVacancies() {
        log.info("Bütün vakansiyalar siyahısı sorğulanır");
        List<JobVacancyResponseDto> result = jobVacancyService.getAllVacancies();

        BaseResponseDto<List<JobVacancyResponseDto>> response = new BaseResponseDto<>();
        response.setSuccess(true);
        response.setMessage("All vacancies fetched successfully");
        response.setData(result);
        response.setTimestamp(LocalDateTime.now());

        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get vacancies by company ID")
    @GetMapping("/company/{companyId}")
    public ResponseEntity<BaseResponseDto<List<JobVacancyResponseDto>>> getVacanciesByCompany(@PathVariable Long companyId) {
        log.info("Şirkət üzrə vakansiyalar sorğulanır. Şirkət ID: {}", companyId);
        List<JobVacancyResponseDto> result = jobVacancyService.getVacanciesByCompany(companyId);

        BaseResponseDto<List<JobVacancyResponseDto>> response = new BaseResponseDto<>();
        response.setSuccess(true);
        response.setMessage("Vacancies for company fetched successfully");
        response.setData(result);
        response.setTimestamp(LocalDateTime.now());

        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Update vacancy information")
    @PutMapping("/{id}")
    public ResponseEntity<BaseResponseDto<JobVacancyResponseDto>> updateVacancy(
            @PathVariable Long id,
            @Valid @RequestBody JobVacancyRequestDto dto) {

        log.info("Vakansiya yenilənir. ID: {}", id);
        JobVacancyResponseDto result = jobVacancyService.updateVacancy(id, dto);

        BaseResponseDto<JobVacancyResponseDto> response = new BaseResponseDto<>();
        response.setSuccess(true);
        response.setMessage("Vacancy successfully updated");
        response.setData(result);
        response.setTimestamp(LocalDateTime.now());

        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Delete vacancy")
    @DeleteMapping("/{id}")
    public ResponseEntity<BaseResponseDto<Void>> deleteVacancy(@PathVariable Long id) {
        log.warn("Vakansiya silinir. ID: {}", id);
        jobVacancyService.deleteVacancy(id);

        BaseResponseDto<Void> response = new BaseResponseDto<>();
        response.setSuccess(true);
        response.setMessage("Vacancy successfully deleted");
        response.setTimestamp(LocalDateTime.now());

        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Search vacancies with pagination")
    @GetMapping("/search")
    public ResponseEntity<BaseResponseDto<Page<JobVacancyResponseDto>>> searchVacancies(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String location,
            @RequestParam(required = false) Double minSalary,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        log.info("Vakansiya axtarışı: title={}, location={}, minSalary={}", title, location, minSalary);

        Page<JobVacancyResponseDto> result = jobVacancyService.searchVacancies(title, location, minSalary, page, size);

        BaseResponseDto<Page<JobVacancyResponseDto>> response = new BaseResponseDto<>();
        response.setSuccess(true);
        response.setMessage("Search results fetched successfully");
        response.setData(result);
        response.setTimestamp(LocalDateTime.now());

        return ResponseEntity.ok(response);
    }
}

