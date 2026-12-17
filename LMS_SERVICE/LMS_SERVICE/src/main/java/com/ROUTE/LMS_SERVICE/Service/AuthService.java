package com.ROUTE.LMS_SERVICE.Service;

import com.ROUTE.LMS_SERVICE.DTOs.RegisterRequest;
import com.ROUTE.LMS_SERVICE.DTOs.RegisterResponse;
import com.ROUTE.LMS_SERVICE.Entity.User;
import com.ROUTE.LMS_SERVICE.Enums.UserRole;
import com.ROUTE.LMS_SERVICE.Exceptions.ApiException;
import com.ROUTE.LMS_SERVICE.Repository.UserREpo;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
@AllArgsConstructor
public class AuthService {
    private final UserREpo userRepo;
    private final PasswordEncoder passwordEncoder;
  @Transactional
    public RegisterResponse register(RegisterRequest registerRequest) {
        String email = registerRequest.email().trim().toLowerCase();
        if(userRepo.existsByEmailIgnoreCase(email)){
            throw new ApiException(

                    "EMAIL_ALREADY_EXISTS",
                    HttpStatus.CONFLICT,
                    "Email already exists"

            );
        }

        User user = new User();
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(registerRequest.password()));
        user.setFullName(registerRequest.fullName());
        user.setPhone(registerRequest.phone());
        user.setRole(UserRole.STUDENT);
        User savedUser = userRepo.save(user);

        return new RegisterResponse(
                savedUser.getId(),
                savedUser.getFullName(),
                savedUser.getEmail(),
                savedUser.getPhone(),
                savedUser.getRole(),
                savedUser.getCreatedAt()
        );
    }
}
