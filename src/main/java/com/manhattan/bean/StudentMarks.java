package com.manhattan.bean;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "student_marks")
public class StudentMarks {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String adminNo; // Links to Student's adminNo
    private String standard;
    private int year;
    private String pfSelect; // Exam type (e.g., "Midterm", "Final")
    private int english;
    private int maths;
    private int science;
}