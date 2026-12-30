package com.nikita.quizweb.service;


import java.util.List;

import com.nikita.quizweb.dto.*;

public interface AdminService {

    AdminDashboardResponse dashboard();

    List<UserRowResponse> users();

    void toggleUser(Long id);

    void deleteUser(Long id);
}
