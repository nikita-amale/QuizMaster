package com.nikita.quizweb.service;



import com.nikita.quizweb.dto.DashboardStatsResponse;
import com.nikita.quizweb.entity.User;

public interface DashboardService {

    DashboardStatsResponse getTeacherDashboard(User teacher);
}