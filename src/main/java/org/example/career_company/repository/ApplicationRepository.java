package org.example.career_company.repository;



import org.example.career_company.entity.Application;
import org.example.career_company.enums.ApplicationStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ApplicationRepository extends JpaRepository<Application, Long> {

    List<Application> findByUserId(Long userId);
    List<Application> findByVacancyId(Long vacancyId);
    List<Application> findByStatus(ApplicationStatus status);
    boolean existsByUserIdAndVacancyId(Long userId, Long vacancyId);
}
