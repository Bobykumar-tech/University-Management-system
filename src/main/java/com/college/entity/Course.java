package com.college.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Table(name = "courses")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(unique = true)
    private String courseCode;

    @NotBlank
    private String courseName;

    private String description;

    @Min(1) @Max(6)
    private int credits;

    private String branch;

    @Min(1) @Max(8)
    private int semester;
}
