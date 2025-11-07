package com.manhattan.config;

import com.manhattan.bean.Student;
import com.manhattan.bean.Teacher;
import com.manhattan.bean.User;
import com.manhattan.repo.StudentRepository;
import com.manhattan.repo.TeacherRepository;
import com.manhattan.repo.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired private UserRepository userRepository;
    @Autowired private TeacherRepository teacherRepository;
    @Autowired private StudentRepository studentRepository;
    @Autowired private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // We check if the data already exists to avoid creating duplicates on every application restart.

        // --- Create Admin User ---
        if (userRepository.findByUsername("admin").isEmpty()) {
            User admin = new User();
            admin.setUsername("admin");
            // IMPORTANT: Passwords must be encoded before saving!
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setRole("Admin");
            userRepository.save(admin);
            System.out.println("Created ADMIN user: admin / admin123");
        }

        // --- Create Teacher 1 (Jane Doe) ---
        if (userRepository.findByUsername("T001").isEmpty()) {
            // Create the User entity for login
            User teacherUser1 = new User();
            teacherUser1.setUsername("T001"); // The username is the teacher's admin number
            teacherUser1.setPassword(passwordEncoder.encode("teacher123"));
            teacherUser1.setRole("Teacher");
            userRepository.save(teacherUser1);

            // Create the corresponding Teacher entity with details
            Teacher teacher1 = new Teacher();
            teacher1.setTeacherAdminNo("T001");
            teacher1.setFullName("Jane Doe");
            teacher1.setDob("1985-05-20");
            teacher1.setPhoneNo("9876543210");
            teacherRepository.save(teacher1);
            System.out.println("Created TEACHER user: T001 / teacher123");
        }
        
        // --- Create Teacher 2 (John Smith) ---
        if (userRepository.findByUsername("T002").isEmpty()) {
            User teacherUser2 = new User();
            teacherUser2.setUsername("T002");
            teacherUser2.setPassword(passwordEncoder.encode("teacher456"));
            teacherUser2.setRole("Teacher");
            userRepository.save(teacherUser2);

            Teacher teacher2 = new Teacher();
            teacher2.setTeacherAdminNo("T002");
            teacher2.setFullName("John Smith");
            teacher2.setDob("1982-11-15");
            teacher2.setPhoneNo("8765432109");
            teacherRepository.save(teacher2);
            System.out.println("Created TEACHER user: T002 / teacher456");
        }

        // --- Create Students ---
        if (studentRepository.findByAdminNoIgnoreCase("S001").isEmpty()) {
            Student student1 = new Student();
            student1.setAdminNo("S001");
            student1.setFullName("Alice Johnson");
            student1.setDob("2010-01-15");
            student1.setStandard("5th");
            student1.setTeacherAdminNo("T001"); // Assigned to Jane Doe
            student1.setFatherName("Bob Johnson");
            studentRepository.save(student1);
        }

        if (studentRepository.findByAdminNoIgnoreCase("S002").isEmpty()) {
            Student student2 = new Student();
            student2.setAdminNo("S002");
            student2.setFullName("Charlie Brown");
            student2.setDob("2010-03-22");
            student2.setStandard("5th");
            student2.setTeacherAdminNo("T001"); // Also assigned to Jane Doe
            student2.setFatherName("David Brown");
            studentRepository.save(student2);
        }
        
        if (studentRepository.findByAdminNoIgnoreCase("S003").isEmpty()) {
            Student student3 = new Student();
            student3.setAdminNo("S003");
            student3.setFullName("Diana Prince");
            student3.setDob("2011-07-30");
            student3.setStandard("4th");
            student3.setTeacherAdminNo("T002"); // Assigned to John Smith
            student3.setFatherName("Zeus Prince");
            studentRepository.save(student3);
        }
        
     // File: src/main/java/com/manhattan/config/DataInitializer.java
        if (userRepository.findByUsername("P_S001").isEmpty()) {
            User parentUser = new User();
            parentUser.setUsername("P_S001");
            parentUser.setPassword(passwordEncoder.encode("parent123"));
            parentUser.setRole("Parent");
            userRepository.save(parentUser);
            System.out.println("Created PARENT user: P_S001 / parent123");
        }
    }
}