package com.vijay.studentresult.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "results")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Result {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long resultId;

    @NotBlank(message = "Subject cannot be blank")
    private String subject;

    @Min(value = 0, message = "Marks cannot be less than 0")
    @Max(value = 100, message = "Marks cannot be more than 100")
    private Integer marks;

    private String grade;

    @ManyToOne
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;

    @PrePersist
    @PreUpdate
    public void calculateGrade() {
        if (marks >= 90) grade = "O";
        else if (marks >= 80) grade = "A+";
        else if (marks >= 70) grade = "A";
        else if (marks >= 60) grade = "B+";
        else if (marks >= 50) grade = "B";
        else grade = "F";
    }
}
