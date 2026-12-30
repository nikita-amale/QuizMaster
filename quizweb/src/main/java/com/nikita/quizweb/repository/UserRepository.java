package com.nikita.quizweb.repository;



import org.springframework.data.jpa.repository.JpaRepository;

import com.nikita.quizweb.entity.User;
import com.nikita.quizweb.enums.Role;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);

    long countByRole(Role role);

    List<User> findByRole(Role role);
}