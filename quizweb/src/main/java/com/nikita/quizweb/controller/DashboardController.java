package com.nikita.quizweb.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import com.nikita.quizweb.dto.DashboardStatsResponse;
import com.nikita.quizweb.entity.User;
import com.nikita.quizweb.repository.UserRepository;
import com.nikita.quizweb.service.DashboardService;

@RestController
@RequestMapping("/api/teacher/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final DashboardService dashboardService;
    private final UserRepository userRepository;

    private User currentUser(
            org.springframework.security.core.userdetails.User principal
    ){
        return userRepository
                .findByEmail(principal.getUsername())
                .orElseThrow();
    }

    @GetMapping
    public DashboardStatsResponse dashboard(
            @AuthenticationPrincipal
            org.springframework.security.core.userdetails.User principal
    ){
        return dashboardService.getTeacherDashboard(
                currentUser(principal)
        );
    }
}