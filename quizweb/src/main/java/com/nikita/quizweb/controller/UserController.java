package com.nikita.quizweb.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import com.nikita.quizweb.entity.User;
import com.nikita.quizweb.repository.UserRepository;
import com.nikita.quizweb.service.AuthService;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class UserController {

    private final UserRepository userRepository;
    private final AuthService authService;

    @GetMapping("/me")
    public ResponseEntity<?> me(
            @AuthenticationPrincipal
            org.springframework.security.core.userdetails.User principal
    ) {

        if (principal == null) {
            return ResponseEntity.status(401).body("Unauthorized");
        }

        return ResponseEntity.ok(
                authService.me(principal.getUsername())
        );
    }
}