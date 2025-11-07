package com.manhattan.repo;

import com.manhattan.bean.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    // For a teacher to get a list of all their assigned students
    List<Student> findByTeacherAdminNo(String teacherAdminNo);

    // For an admin or teacher to search for their students by name
    List<Student> findByTeacherAdminNoAndFullNameContainingIgnoreCase(String teacherAdminNo, String name);

    // Using Optional is safer for finding a single student
    Optional<Student> findByAdminNoIgnoreCase(String adminNo);

    // For an admin to search ALL students by name
    List<Student> findByFullNameContainingIgnoreCase(String fullName);
}