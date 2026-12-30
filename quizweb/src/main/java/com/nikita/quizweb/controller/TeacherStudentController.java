package com.nikita.quizweb.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import com.nikita.quizweb.dto.ResultResponse;
import com.nikita.quizweb.dto.StudentResultHistoryDto;
import com.nikita.quizweb.dto.StudentSummaryDto;
import com.nikita.quizweb.service.TeacherStudentService;

import java.util.List;

@RestController
@RequestMapping("/api/teacher/students")
@RequiredArgsConstructor
public class TeacherStudentController {

    private final TeacherStudentService service;

    @GetMapping
    public List<StudentSummaryDto> all() {
        return service.getStudents();
    }

    @PutMapping("/{id}/toggle")
    public void toggle(
            @PathVariable Long id
    ) {
        service.toggleActive(id);
    }

    @GetMapping("/{id}")
    public StudentSummaryDto detail(
            @PathVariable Long id
    ){
        return service.getStudent(id);
    }

    @GetMapping("/{id}/results")
    public List<StudentResultHistoryDto> results(
            @PathVariable Long id
    ){
        return service.getStudentResults(id);
    }
}
