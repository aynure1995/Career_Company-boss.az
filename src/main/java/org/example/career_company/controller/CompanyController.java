package org.example.career_company.controller;



import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.example.career_company.service.abstrac.CompanyService;
import org.example.career_company.dto.request.CompanyRequestDto;
import org.example.career_company.dto.response.BaseResponseDto;
import org.example.career_company.dto.response.CompanyResponseDto;
import org.example.career_company.dto.response.JobVacancyResponseDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/v1/companies")
@Slf4j
@Tag(name = "Companies", description = "Company operations")
public class CompanyController {

    private final CompanyService companyService;


    public CompanyController(CompanyService companyService) {
        this.companyService = companyService;
    }

    @PostMapping
    public ResponseEntity<BaseResponseDto<CompanyResponseDto>> createCompany(@Valid @RequestBody CompanyRequestDto dto) {
        log.info("Yeni şirkət yaradılır: {}", dto.getName());
        CompanyResponseDto result = companyService.createCompany(dto);

        BaseResponseDto<CompanyResponseDto> response = new BaseResponseDto<>();
        response.setSuccess(true);
        response.setMessage("Company successfully created");
        response.setData(result);
        response.setTimestamp(LocalDateTime.now());

        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<BaseResponseDto<List<CompanyResponseDto>>> getAllCompanies() {
        log.info("Bütün şirkətlər siyahısı sorğulanır");
        List<CompanyResponseDto> result = companyService.getAllCompanies();

        BaseResponseDto<List<CompanyResponseDto>> response = new BaseResponseDto<>();
        response.setSuccess(true);
        response.setMessage("Companies fetched successfully");
        response.setData(result);
        response.setTimestamp(LocalDateTime.now());

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BaseResponseDto<CompanyResponseDto>> getCompanyById(@PathVariable Long id) {
        CompanyResponseDto result = companyService.getCompanyById(id);

        BaseResponseDto<CompanyResponseDto> response = new BaseResponseDto<>();
        response.setSuccess(true);
        response.setMessage("Company found");
        response.setData(result);
        response.setTimestamp(LocalDateTime.now());

        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BaseResponseDto<CompanyResponseDto>> updateCompany(@PathVariable Long id,
                                                                             @Valid @RequestBody CompanyRequestDto dto) {
        CompanyResponseDto result = companyService.updateCompany(id, dto);

        BaseResponseDto<CompanyResponseDto> response = new BaseResponseDto<>();
        response.setSuccess(true);
        response.setMessage("Company successfully updated");
        response.setData(result);
        response.setTimestamp(LocalDateTime.now());

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<BaseResponseDto<Void>> deleteCompany(@PathVariable Long id) {
        companyService.deleteCompany(id);

        BaseResponseDto<Void> response = new BaseResponseDto<>();
        response.setSuccess(true);
        response.setMessage("Company successfully deleted");
        response.setTimestamp(LocalDateTime.now());

        return ResponseEntity.ok(response);
    }

    @GetMapping("/paged")
    public ResponseEntity<BaseResponseDto<Page<CompanyResponseDto>>> getAllCompaniesPaged(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(page, size, Sort.by("name").ascending());
        Page<CompanyResponseDto> result = companyService.getAllCompanies(pageable);

        BaseResponseDto<Page<CompanyResponseDto>> response = new BaseResponseDto<>();
        response.setSuccess(true);
        response.setMessage("Companies fetched with pagination");
        response.setData(result);
        response.setTimestamp(LocalDateTime.now());

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{companyId}/vacancies")
    public ResponseEntity<BaseResponseDto<List<JobVacancyResponseDto>>> getVacanciesByCompany(@PathVariable Long companyId) {
        List<JobVacancyResponseDto> result = companyService.getVacanciesByCompany(companyId);

        BaseResponseDto<List<JobVacancyResponseDto>> response = new BaseResponseDto<>();
        response.setSuccess(true);
        response.setMessage("Vacancies for company fetched");
        response.setData(result);
        response.setTimestamp(LocalDateTime.now());

        return ResponseEntity.ok(response);
    }
}
