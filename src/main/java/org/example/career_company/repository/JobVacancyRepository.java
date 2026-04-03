package org.example.career_company.repository;


import org.example.career_company.entity.JobVacancy;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;

public interface JobVacancyRepository extends JpaRepository<JobVacancy, Long>, JpaSpecificationExecutor<JobVacancy> {

    List<JobVacancy> findByCompanyId(Long companyId);
}
