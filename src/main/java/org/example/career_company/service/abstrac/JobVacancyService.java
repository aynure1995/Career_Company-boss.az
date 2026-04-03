package org.example.career_company.service.abstrac;




import org.example.career_company.dto.request.JobVacancyRequestDto;
import org.example.career_company.dto.response.JobVacancyResponseDto;
import org.springframework.data.domain.Page;
import java.util.List;

public interface JobVacancyService {
    JobVacancyResponseDto createVacancy(Long companyId, JobVacancyRequestDto dto);
    List<JobVacancyResponseDto> getAllVacancies();
    List<JobVacancyResponseDto> getVacanciesByCompany(Long companyId);
    JobVacancyResponseDto updateVacancy(Long id, JobVacancyRequestDto dto);

    Page<JobVacancyResponseDto> searchVacancies(String title, String location, Double minSalary, int page, int size);

    void deleteVacancy(Long id);
}
