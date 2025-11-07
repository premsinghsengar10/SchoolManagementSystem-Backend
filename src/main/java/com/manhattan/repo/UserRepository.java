package com.manhattan.repo;

import com.manhattan.bean.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Using Optional is safer than returning User, as it prevents NullPointerExceptions.
    Optional<User> findByUsername(String username);
}