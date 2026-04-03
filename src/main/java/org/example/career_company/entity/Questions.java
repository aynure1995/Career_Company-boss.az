package org.example.career_company.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="questions")
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Questions {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length=2000,nullable=false)
    private String content;

    @ManyToOne
    @JoinColumn(name="user_id",nullable = false)
    @ToString.Exclude
    private User user;
}
