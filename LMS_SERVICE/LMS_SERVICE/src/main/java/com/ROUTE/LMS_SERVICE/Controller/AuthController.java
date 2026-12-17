package com.ROUTE.LMS_SERVICE.Controller;

import com.ROUTE.LMS_SERVICE.DTOs.RegisterRequest;
import com.ROUTE.LMS_SERVICE.DTOs.RegisterResponse;
import com.ROUTE.LMS_SERVICE.Repository.UserREpo;
import com.ROUTE.LMS_SERVICE.Service.AuthService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
@AllArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<RegisterResponse> registerUser(
            @Valid @RequestBody RegisterRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(authService.register(request));

    }
}