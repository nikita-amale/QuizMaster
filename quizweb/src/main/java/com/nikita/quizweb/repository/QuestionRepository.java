package com.nikita.quizweb.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.nikita.quizweb.entity.Question;
import com.nikita.quizweb.entity.Quiz;

import java.util.List;

public interface QuestionRepository
        extends JpaRepository<Question, Long> {

    List<Question> findByQuiz(Quiz quiz);

    long countByQuiz(Quiz quiz);

    void deleteByQuiz(Quiz quiz);
}