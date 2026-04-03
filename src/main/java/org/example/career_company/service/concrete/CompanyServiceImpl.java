package org.example.career_company.service.concrete;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.career_company.service.abstrac.CompanyService;
import org.example.career_company.dto.request.CompanyRequestDto;
import org.example.career_company.dto.response.CompanyResponseDto;
import org.example.career_company.dto.response.JobVacancyResponseDto;
import org.example.career_company.mapper.CompanyMapper;
import org.example.career_company.mapper.JobVacancyMapper;
import org.example.career_company.entity.Company;
import org.example.career_company.repository.CompanyRepository;
import org.example.career_company.repository.JobVacancyRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class CompanyServiceImpl implements CompanyService {

    private final CompanyRepository companyRepository;
    private final JobVacancyRepository jobVacancyRepository;

    @Override
    public CompanyResponseDto createCompany(CompanyRequestDto dto) {
        Company company = CompanyMapper.toEntity(dto);
        Company saved = companyRepository.save(company);
        log.info("New company created: {}", saved.getName());
        return CompanyMapper.toResponse(saved);
    }

    @Override
    public List<CompanyResponseDto> getAllCompanies() {
        log.info("Listing all companies");
        return companyRepository.findAll()
                .stream()
                .map(CompanyMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public CompanyResponseDto getCompanyById(Long id) {
        log.info("Searching for company by ID: {}", id);
        Company company = companyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Company not found!"));
        return CompanyMapper.toResponse(company);
    }

    @Override
    public CompanyResponseDto updateCompany(Long id, CompanyRequestDto dto) {
        log.info("Updating company with ID: {}", id);
        Company existing = companyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Company not found!"));

        existing.setName(dto.getName());
        existing.setDescription(dto.getDescription());
        existing.setLocation(dto.getLocation());
        existing.setEmail(dto.getEmail());

        Company saved = companyRepository.save(existing);
        log.info("Company updated successfully: {}", saved.getId());
        return CompanyMapper.toResponse(saved);
    }

    @Override
    public void deleteCompany(Long id) {
        log.warn("Company is being deleted: {}", id);
        companyRepository.deleteById(id);
    }

    @Override
    public Page<CompanyResponseDto> getAllCompanies(Pageable pageable) {
        log.info("Companies listed with pagination: page={}, size={}", pageable.getPageNumber(), pageable.getPageSize());
        return companyRepository.findAll(pageable)
                .map(CompanyMapper::toResponse);
    }

    @Override
    public List<JobVacancyResponseDto> getVacanciesByCompany(Long companyId) {
        log.info("Vacancies listed for the company: {}", companyId);
        return jobVacancyRepository.findByCompanyId(companyId)
                .stream()
                .map(JobVacancyMapper::toResponse)
                .collect(Collectors.toList());
    }
}
