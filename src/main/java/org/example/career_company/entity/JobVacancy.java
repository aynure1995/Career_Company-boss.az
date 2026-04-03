package org.example.career_company.entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "vacancies")
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JobVacancy {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Vacancy name cannot be empty")
    private String title;

    @Column(length = 2000)
    private String description;

    @Column(length = 1000)
    private String requirements;
    private String location;
    private Double salary;


    @ManyToOne
    @JoinColumn(name = "company_id", nullable = false)
    @ToString.Exclude
    private Company company;


    @OneToMany(mappedBy = "vacancy", cascade = CascadeType.ALL)
    @ToString.Exclude
    private List<Application> applications = new ArrayList<>();


}
