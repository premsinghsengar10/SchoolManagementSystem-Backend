package com.manhattan.repo;

import com.manhattan.bean.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TeacherRepository extends JpaRepository<Teacher, Long> {

    // Needed to find a teacher by their unique ID for login/association
    Optional<Teacher> findByTeacherAdminNo(String teacherAdminNo);

    // Needed for the Admin's search feature
    List<Teacher> findByFullNameContainingIgnoreCase(String fullName);
}