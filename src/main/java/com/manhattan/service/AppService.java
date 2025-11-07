package com.manhattan.service;

import com.manhattan.bean.*;
import com.manhattan.dto.ParentDashboardDTO;
import com.manhattan.repo.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

@Service
public class AppService {

    // We inject all the repositories here so the service can talk to the database.
    @Autowired private StudentRepository studentRepository;
    @Autowired private TeacherRepository teacherRepository;
    @Autowired private StudentAttendanceRepository attendanceRepository;
    @Autowired private StudentMarksRepository marksRepository;
    @Autowired private FeesRepository feesRepository;

    // --- Student Related Methods ---

    /**
     * For ADMIN role: Gets a list of all students in the school.
     * If a 'searchTerm' is provided, it filters the list by student name.
     */
    public List<Student> getAllStudents(String searchTerm) {
        if (StringUtils.hasText(searchTerm)) {
            return studentRepository.findByFullNameContainingIgnoreCase(searchTerm);
        }
        return studentRepository.findAll();
    }

    /**
     * For TEACHER role: Gets only the students assigned to a specific teacher.
     * If a 'searchTerm' is provided, it filters the list by student name.
     */
    public List<Student> getStudentsByTeacher(String teacherAdminNo, String searchTerm) {
         if (StringUtils.hasText(searchTerm)) {
            return studentRepository.findByTeacherAdminNoAndFullNameContainingIgnoreCase(teacherAdminNo, searchTerm);
        }
        return studentRepository.findByTeacherAdminNo(teacherAdminNo);
    }

    /**
     * Gets the complete details for a single student using their unique admin number.
     * It will throw an error if no student is found.
     */
    public Student getStudentByAdminNo(String adminNo) {
        return studentRepository.findByAdminNoIgnoreCase(adminNo)
            .orElseThrow(() -> new RuntimeException("Student not found with admin number: " + adminNo));
    }
    
    public Student updateStudent(Long id, Student studentDetails) {
        Student student = studentRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));
        // Update fields
        student.setFullName(studentDetails.getFullName());
        student.setAdminNo(studentDetails.getAdminNo());
        student.setStandard(studentDetails.getStandard());
        student.setDob(studentDetails.getDob());
        student.setPhoneNo(studentDetails.getPhoneNo());
        student.setFatherName(studentDetails.getFatherName());
        student.setMotherName(studentDetails.getMotherName());
        student.setAddress(studentDetails.getAddress());
        student.setTeacherAdminNo(studentDetails.getTeacherAdminNo());
        return studentRepository.save(student);
    }
    
    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }

    // --- New CRUD methods for Teacher ---
    public Teacher updateTeacher(Long id, Teacher teacherDetails) {
        Teacher teacher = teacherRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Teacher not found with id: " + id));
        // Update fields
        teacher.setFullName(teacherDetails.getFullName());
        teacher.setTeacherAdminNo(teacherDetails.getTeacherAdminNo());
        teacher.setDob(teacherDetails.getDob());
        teacher.setPhoneNo(teacherDetails.getPhoneNo());
        return teacherRepository.save(teacher);
    }

    public void deleteTeacher(Long id) {
        teacherRepository.deleteById(id);
    }

    // --- New CRUD method for Fees ---
    public void deleteFee(Long id) {
        feesRepository.deleteById(id);
    }

    /**
     * For ADMIN role: Saves a new student's details to the database.
     */
    public Student addStudent(Student student) {
        return studentRepository.save(student);
    }

    // --- Teacher Related Methods ---

    /**
     * For ADMIN role: Gets a list of all teachers.
     * If a 'searchTerm' is provided, it filters the list by teacher name.
     */
    public List<Teacher> getAllTeachers(String searchTerm) {
        if (StringUtils.hasText(searchTerm)) {
            return teacherRepository.findByFullNameContainingIgnoreCase(searchTerm);
        }
        return teacherRepository.findAll();
    }

    /**
     * For ADMIN role: Saves a new teacher's details to the database.
     */
    public Teacher addTeacher(Teacher teacher) {
        return teacherRepository.save(teacher);
    }

    // --- Methods for Student-Specific Data ---

    public List<StudentAttendance> getAttendanceForStudent(String adminNo) {
        return attendanceRepository.findByAdminNoIgnoreCase(adminNo);
    }

    public StudentAttendance addAttendance(StudentAttendance attendance) {
        // This calls the calculation logic inside the StudentAttendance entity before saving.
        attendance.calculatePercentageAndStatus();
        return attendanceRepository.save(attendance);
    }

    public List<StudentMarks> getMarksForStudent(String adminNo) {
        return marksRepository.findByAdminNoIgnoreCase(adminNo);
    }

    public StudentMarks addMarks(StudentMarks marks) {
        return marksRepository.save(marks);
    }

    public List<Fees> getFeesForStudent(String adminNo) {
        return feesRepository.findByAdminNoIgnoreCase(adminNo);
    }

    public Fees addOrUpdateFee(Fees fee) {
        // This calls the calculation logic inside the Fees entity before saving.
        fee.calculateBalanceAndStatus();
        return feesRepository.save(fee);
    }
    
 // Add these new methods to src/main/java/com/manhattan/service/AppService.java

    public StudentMarks updateMarks(Long id, StudentMarks marksDetails) {
        StudentMarks marks = marksRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Marks record not found with id: " + id));
        marks.setEnglish(marksDetails.getEnglish());
        marks.setMaths(marksDetails.getMaths());
        marks.setScience(marksDetails.getScience());
        marks.setPfSelect(marksDetails.getPfSelect());
        marks.setYear(marksDetails.getYear());
        return marksRepository.save(marks);
    }

    public void deleteMarks(Long id) {
        marksRepository.deleteById(id);
    }

    public StudentAttendance updateAttendance(Long id, StudentAttendance attendanceDetails) {
        StudentAttendance attendance = attendanceRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Attendance record not found with id: " + id));
        attendance.setNoOfDaysAttended(attendanceDetails.getNoOfDaysAttended());
        attendance.setTotalNoOfWorkingDays(attendanceDetails.getTotalNoOfWorkingDays());
        attendance.setMonth(attendanceDetails.getMonth());
        attendance.calculatePercentageAndStatus(); // Recalculate
        return attendanceRepository.save(attendance);
    }

    public void deleteAttendance(Long id) {
        attendanceRepository.deleteById(id);
    }
    
    public ParentDashboardDTO getParentDashboardData(String parentUsername) {
        // Enforce the username convention "P_STUDENT_ADMIN_NO"
        if (parentUsername == null || !parentUsername.startsWith("P_")) {
            throw new IllegalArgumentException("Invalid parent username format.");
        }
        // Extract the student's admin number
        String studentAdminNo = parentUsername.substring(2);

        // Use existing methods to fetch all data
        Student student = this.getStudentByAdminNo(studentAdminNo);
        List<StudentMarks> marks = this.getMarksForStudent(studentAdminNo);
        List<StudentAttendance> attendance = this.getAttendanceForStudent(studentAdminNo);

        // Return the bundled DTO
        return new ParentDashboardDTO(student, marks, attendance);
    }

	
}