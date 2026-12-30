package com.nikita.quizweb.service;

import java.util.List;

import com.nikita.quizweb.dto.ResultResponse;
import com.nikita.quizweb.dto.StudentResultHistoryDto;
import com.nikita.quizweb.dto.StudentSummaryDto;

public interface TeacherStudentService {

    List<StudentSummaryDto> getStudents();

    void toggleActive(Long id);

    StudentSummaryDto getStudent(Long id);

    List<StudentResultHistoryDto> getStudentResults(Long id);
}