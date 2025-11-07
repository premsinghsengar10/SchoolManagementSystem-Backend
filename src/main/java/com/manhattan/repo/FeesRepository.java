package com.manhattan.repo;

import com.manhattan.bean.Fees;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FeesRepository extends JpaRepository<Fees, Long> {

    // Find all fee records for a specific student
    List<Fees> findByAdminNoIgnoreCase(String adminNo);
}