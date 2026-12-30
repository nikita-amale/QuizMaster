package com.nikita.quizweb.service;

import org.springframework.data.domain.Page;

import com.nikita.quizweb.dto.*;
import com.nikita.quizweb.entity.User;

import java.util.List;

public interface QuizService {

    QuizResponse createQuiz(
            QuizRequest request,
            User teacher
    );

    QuizResponse updateQuiz(
            Long id,
            QuizRequest request,
            User teacher
    );

    void deleteQuiz(Long id, User teacher);

    Page<QuizResponse> getTeacherQuizzes(
            User teacher,
            int page,
            int size
    );

    QuizResponse getQuiz(Long id);

    List<QuizResponse> getPublicQuizzes();
}