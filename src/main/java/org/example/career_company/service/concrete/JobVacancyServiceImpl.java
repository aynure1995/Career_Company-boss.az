package org.example.career_company.service.concrete;



import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.career_company.service.abstrac.JobVacancyService;
import org.example.career_company.dto.request.JobVacancyRequestDto;
import org.example.career_company.dto.response.JobVacancyResponseDto;
import org.example.career_company.mapper.JobVacancyMapper;
import org.example.career_company.entity.Company;
import org.example.career_company.entity.JobVacancy;
import org.example.career_company.repository.CompanyRepository;
import org.example.career_company.repository.JobVacancyRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class JobVacancyServiceImpl implements JobVacancyService {

    private final JobVacancyRepository jobVacancyRepository;
    private final CompanyRepository companyRepository;

    @Override
    public JobVacancyResponseDto createVacancy(Long companyId, JobVacancyRequestDto dto) {
        Company company = companyRepository.findById(companyId)
                .orElseThrow(() -> new RuntimeException("Company tapılmadı!"));
        JobVacancy vacancy = JobVacancyMapper.toEntity(dto, company);
        return JobVacancyMapper.toResponse(jobVacancyRepository.save(vacancy));
    }

    @Override
    public List<JobVacancyResponseDto> getAllVacancies() {
        return jobVacancyRepository.findAll().stream().map(JobVacancyMapper::toResponse).toList();
    }

    @Override
    public List<JobVacancyResponseDto> getVacanciesByCompany(Long companyId) {
        return jobVacancyRepository.findByCompanyId(companyId).stream().map(JobVacancyMapper::toResponse).toList();
    }

    @Override
    public JobVacancyResponseDto updateVacancy(Long id, JobVacancyRequestDto dto) {
        JobVacancy existing = jobVacancyRepository.findById(id).orElseThrow(() -> new RuntimeException("Not found"));
        existing.setTitle(dto.getTitle());
        existing.setLocation(dto.getLocation());
        existing.setSalary(dto.getSalary());
        return JobVacancyMapper.toResponse(jobVacancyRepository.save(existing));
    }

    @Override
    public Page<JobVacancyResponseDto> searchVacancies(String title, String location, Double minSalary, int page, int size) {
        log.info("Searching vacancies...");

        Specification<JobVacancy> spec = (root, query, cb) -> cb.conjunction();

        if (title != null && !title.isEmpty()) {
            spec = spec.and((root, query, cb) ->
                    cb.like(cb.lower(root.get("title")), "%" + title.toLowerCase() + "%"));
        }

        if (location != null && !location.isEmpty()) {
            spec = spec.and((root, query, cb) ->
                    cb.like(cb.lower(root.get("location")), "%" + location.toLowerCase() + "%"));
        }

        if (minSalary != null) {
            spec = spec.and((root, query, cb) ->
                    cb.greaterThanOrEqualTo(root.get("salary"), minSalary));
        }

        Pageable pageable = PageRequest.of(page, size);

        return jobVacancyRepository.findAll(spec, pageable)
                .map(JobVacancyMapper::toResponse);
    }


    @Override
    public void deleteVacancy(Long id) {
        jobVacancyRepository.deleteById(id);
    }
}
