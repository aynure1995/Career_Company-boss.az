package org.example.career_company.service.abstrac;


import org.example.career_company.enums.ApplicationStatus;
import org.springframework.stereotype.Service;

@Service
public interface ApplicationService {
    String applyToJob(Long userId, Long vacancyId);
    void updateStatus(Long applicationId, ApplicationStatus newStatus);
}
