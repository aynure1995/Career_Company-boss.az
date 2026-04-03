package org.example.career_company.repository;


import org.example.career_company.entity.Training;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TrainingRepository extends JpaRepository<Training, Long> {
    List<Training> findByRelatedSkillsContaining(String skill);
}