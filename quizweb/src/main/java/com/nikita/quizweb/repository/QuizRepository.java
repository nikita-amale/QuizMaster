package com.nikita.quizweb.repository;

import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.JpaRepository;

import com.nikita.quizweb.entity.Quiz;
import com.nikita.quizweb.entity.User;
import com.nikita.quizweb.enums.Visibility;

import java.util.List;

public interface QuizRepository
        extends JpaRepository<Quiz, Long> {

    Page<Quiz> findByTeacher(User teacher, Pageable pageable);

    Page<Quiz> findByTitleContainingIgnoreCase(
            String keyword,
            Pageable pageable
    );

    long countByTeacher(User teacher);

    long countByTeacherAndStatus(User teacher, String status);

    List<Quiz> findTop5ByTeacher(User teacher);

    long count();

    List<Quiz> findByVisibility(Visibility visibility);
}
