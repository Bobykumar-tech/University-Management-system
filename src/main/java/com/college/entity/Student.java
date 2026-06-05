package com.college.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "students")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Name is required")
    private String name;

    @Email(message = "Enter valid email")
    @NotBlank(message = "Email is required")
    @Column(unique = true)
    private String email;

    private String phone;
    private String address;

    @NotBlank(message = "Branch is required")
    private String branch;

    @Min(1) @Max(8)
    private int semester;

    private String rollNumber;
    private LocalDate enrollmentDate;

    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;
}
