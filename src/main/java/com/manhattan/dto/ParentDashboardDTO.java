package com.manhattan.dto;

import com.manhattan.bean.Student;
import com.manhattan.bean.StudentAttendance;
import com.manhattan.bean.StudentMarks;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class ParentDashboardDTO {
    private Student studentDetails;
    private List<StudentMarks> marksList;
    private List<StudentAttendance> attendanceList;
}