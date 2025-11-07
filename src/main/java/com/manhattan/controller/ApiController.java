package com.manhattan.controller;

import com.manhattan.bean.*;
import com.manhattan.dto.ParentDashboardDTO;
import com.manhattan.service.AppService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ApiController {

    @Autowired
    private AppService appService;

    // --- ADMIN-ONLY ENDPOINTS ---

    @GetMapping("/admin/students")
    @PreAuthorize("hasRole('ADMIN')")
    public List<Student> getAllStudents(@RequestParam(required = false) String search) {
        return appService.getAllStudents(search);
    }

    @PostMapping("/admin/students")
    @PreAuthorize("hasRole('ADMIN')")
    public Student addStudent(@RequestBody Student student) {
        return appService.addStudent(student);
    }

    @GetMapping("/admin/teachers")
    @PreAuthorize("hasRole('ADMIN')")
    public List<Teacher> getAllTeachers(@RequestParam(required = false) String search) {
        return appService.getAllTeachers(search);
    }

    // --- TEACHER-ONLY ENDPOINTS ---

    @GetMapping("/teacher/students")
    @PreAuthorize("hasRole('TEACHER')")
    public List<Student> getStudentsForTeacher(@RequestParam(required = false) String search) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String teacherUsername = authentication.getName(); // This will be the teacher's adminNo (e.g., "T001")
        return appService.getStudentsByTeacher(teacherUsername, search);
    }

    // --- ENDPOINTS ACCESSIBLE BY BOTH ADMIN AND TEACHER ---

    @GetMapping("/students/{adminNo}")
    @PreAuthorize("hasAnyRole('ADMIN', 'TEACHER')")
    public Student getStudentDetails(@PathVariable String adminNo) {
        return appService.getStudentByAdminNo(adminNo);
    }

    @GetMapping("/students/{adminNo}/attendance")
    @PreAuthorize("hasAnyRole('ADMIN', 'TEACHER')")
    public List<StudentAttendance> getStudentAttendance(@PathVariable String adminNo) {
        return appService.getAttendanceForStudent(adminNo);
    }

    @PostMapping("/students/attendance")
    @PreAuthorize("hasAnyRole('ADMIN', 'TEACHER')")
    public StudentAttendance addStudentAttendance(@RequestBody StudentAttendance attendance) {
        return appService.addAttendance(attendance);
    }

    @GetMapping("/students/{adminNo}/marks")
    @PreAuthorize("hasAnyRole('ADMIN', 'TEACHER')")
    public List<StudentMarks> getStudentMarks(@PathVariable String adminNo) {
        return appService.getMarksForStudent(adminNo);
    }
    
    @PostMapping("/students/marks")
    @PreAuthorize("hasAnyRole('ADMIN', 'TEACHER')")
    public StudentMarks addStudentMarks(@RequestBody StudentMarks marks) {
        return appService.addMarks(marks);
    }

    @GetMapping("/students/{adminNo}/fees")
    @PreAuthorize("hasAnyRole('ADMIN', 'TEACHER')")
    public List<Fees> getStudentFees(@PathVariable String adminNo) {
        return appService.getFeesForStudent(adminNo);
    }

    @PostMapping("/students/fees")
    @PreAuthorize("hasRole('ADMIN')") // Only Admin can add/update fees
    public Fees addStudentFee(@RequestBody Fees fee) {
        return appService.addOrUpdateFee(fee);
    }
    
 // ... (keep existing @GetMapping and @PostMapping methods)

 // --- ADMIN-ONLY CRUD ENDPOINTS ---

 @PutMapping("/admin/students/{id}")
 @PreAuthorize("hasRole('ADMIN')")
 public Student updateStudent(@PathVariable Long id, @RequestBody Student studentDetails) {
     return appService.updateStudent(id, studentDetails);
 }

 @DeleteMapping("/admin/students/{id}")
 @PreAuthorize("hasRole('ADMIN')")
 public ResponseEntity<?> deleteStudent(@PathVariable Long id) {
     appService.deleteStudent(id);
     return ResponseEntity.ok().build();
 }

 @PostMapping("/admin/teachers") // This was missing before
 @PreAuthorize("hasRole('ADMIN')")
 public Teacher addTeacher(@RequestBody Teacher teacher) {
     return appService.addTeacher(teacher);
 }

 @PutMapping("/admin/teachers/{id}")
 @PreAuthorize("hasRole('ADMIN')")
 public Teacher updateTeacher(@PathVariable Long id, @RequestBody Teacher teacherDetails) {
     return appService.updateTeacher(id, teacherDetails);
 }

 @DeleteMapping("/admin/teachers/{id}")
 @PreAuthorize("hasRole('ADMIN')")
 public ResponseEntity<?> deleteTeacher(@PathVariable Long id) {
     appService.deleteTeacher(id);
     return ResponseEntity.ok().build();
 }

 // --- FEE MANAGEMENT ---

 @DeleteMapping("/students/fees/{id}")
 @PreAuthorize("hasRole('ADMIN')")
 public ResponseEntity<?> deleteFee(@PathVariable Long id) {
     appService.deleteFee(id);
     return ResponseEntity.ok().build();
 }
 
//Add these new endpoints to src/main/java/com/manhattan/controller/ApiController.java

@PutMapping("/students/marks/{id}")
@PreAuthorize("hasAnyRole('ADMIN', 'TEACHER')")
public StudentMarks updateStudentMarks(@PathVariable Long id, @RequestBody StudentMarks marksDetails) {
  return appService.updateMarks(id, marksDetails);
}

@DeleteMapping("/students/marks/{id}")
@PreAuthorize("hasAnyRole('ADMIN', 'TEACHER')")
public ResponseEntity<?> deleteStudentMarks(@PathVariable Long id) {
  appService.deleteMarks(id);
  return ResponseEntity.ok().build();
}

@PutMapping("/students/attendance/{id}")
@PreAuthorize("hasAnyRole('ADMIN', 'TEACHER')")
public StudentAttendance updateStudentAttendance(@PathVariable Long id, @RequestBody StudentAttendance attendanceDetails) {
  return appService.updateAttendance(id, attendanceDetails);
}

@DeleteMapping("/students/attendance/{id}")
@PreAuthorize("hasAnyRole('ADMIN', 'TEACHER')")
public ResponseEntity<?> deleteStudentAttendance(@PathVariable Long id) {
  appService.deleteAttendance(id);
  return ResponseEntity.ok().build();
}

@GetMapping("/parent/my-child")
@PreAuthorize("hasRole('PARENT')")
public ParentDashboardDTO getParentDashboard() {
    // Get the username of the currently logged-in user
    Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
    String username = authentication.getName();
    return appService.getParentDashboardData(username);
    
}
 
 
}