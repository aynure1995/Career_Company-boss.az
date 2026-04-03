package org.example.career_company.entity;


import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "trainings")
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Training {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(length = 2000)
    private String description;

    private String provider;

    private Integer duration;

    private String level;

    @Column(length = 1000)
    private String relatedSkills;

    @ManyToMany(mappedBy = "trainings")
    @ToString.Exclude
    private List<User> students = new ArrayList<>();


}
