package com.manhattan.bean;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "student_attendance")
public class StudentAttendance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String adminNo; // Links to Student's adminNo
    private int noOfDaysAttended;
    private int totalNoOfWorkingDays;
    private double percentage;
    private String month;
    private String status;

    /**
     * Calculates the attendance percentage and sets the status accordingly.
     * This method should be called before saving the entity.
     */
    public void calculatePercentageAndStatus() {
        if (totalNoOfWorkingDays > 0) {
            this.percentage = ((double) noOfDaysAttended / totalNoOfWorkingDays) * 100;
        } else {
            this.percentage = 0.0;
        }

        // Round percentage to 2 decimal places for neatness
        this.percentage = Math.round(this.percentage * 100.0) / 100.0;

        this.status = (this.percentage < 75) ? "Low Attendance" : "Good Attendance";
    }
}