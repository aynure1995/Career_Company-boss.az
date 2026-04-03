package org.example.career_company.specification;


import org.example.career_company.entity.JobVacancy;
import org.springframework.data.jpa.domain.Specification;

public class JobVacancySpecification {

    public static Specification<JobVacancy> hasTitle(String title) {
        return (root, query, cb) -> cb.like(root.get("title"), "%" + title + "%");
    }

    public static Specification<JobVacancy> hasLocation(String location) {
        return (root, query, cb) -> cb.equal(root.get("location"), location);
    }

    public static Specification<JobVacancy> hasSalaryGreaterThan(Double salary) {
        return (root, query, cb) -> cb.greaterThan(root.get("salary"), salary);
    }
}