package com.nikita.quizweb.service;


import java.util.List;

import com.nikita.quizweb.dto.*;
import com.nikita.quizweb.entity.User;

public interface QuestionService {

    QuestionResponse addQuestion(
            Long quizId,
            QuestionRequest request,
            User teacher
    );

    List<QuestionResponse> getQuestions(
            Long quizId,
            User teacher
    );

    QuestionResponse updateQuestion(
            Long id,
            QuestionRequest request,
            User teacher
    );

    void deleteQuestion(
            Long id,
            User teacher
    );

    void bulkAdd(
            Long quizId,
            BulkQuestionRequest request,
            User teacher
    );
}
