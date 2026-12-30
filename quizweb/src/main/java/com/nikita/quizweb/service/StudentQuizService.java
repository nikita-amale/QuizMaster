package com.nikita.quizweb.service;


import java.util.List;

import com.nikita.quizweb.dto.*;
import com.nikita.quizweb.entity.Result;
import com.nikita.quizweb.entity.User;

public interface StudentQuizService {

    List<StudentQuestionResponse> startQuiz(
            Long quizId,
            User student
    );

    ResultResponse submitQuiz(
            SubmitQuizRequest request,
            User student
    );

//    List<QuizResponse> getPublicQuizzes();

    List<Result> leaderboard(Long quizId);
}