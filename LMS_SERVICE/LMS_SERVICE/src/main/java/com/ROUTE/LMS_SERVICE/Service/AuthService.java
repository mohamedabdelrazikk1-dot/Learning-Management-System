package com.ROUTE.LMS_SERVICE.Service;

import com.ROUTE.LMS_SERVICE.DTOs.LoginRequest;
import com.ROUTE.LMS_SERVICE.DTOs.RegisterRequest;
import com.ROUTE.LMS_SERVICE.DTOs.AuthResponse;
import com.ROUTE.LMS_SERVICE.Entity.User;
import com.ROUTE.LMS_SERVICE.Enums.UserRole;
import com.ROUTE.LMS_SERVICE.Exceptions.ApiException;
import com.ROUTE.LMS_SERVICE.Repository.UserREpo;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class AuthService {
    private final UserREpo userRepo;
    private final UserDetailsService userDetailsService;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
  @Transactional
    public AuthResponse register(RegisterRequest registerRequest) {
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

      UserDetails userDetails= userDetailsService.loadUserByUsername(savedUser.getEmail());
      String token = jwtService.generateToken(userDetails);

      return new AuthResponse(
              token,
              jwtService.getIssuer(),
              jwtService.getExpireAt()
      );
    }



    public AuthResponse login(LoginRequest loginRequest) {
      Authentication auth = authenticationManager.authenticate(
              new UsernamePasswordAuthenticationToken(loginRequest.email(), loginRequest.password())

      );

      UserDetails userDetails = (UserDetails) auth.getPrincipal();
      String token = jwtService.generateToken(userDetails);
      return new AuthResponse(
              token,
              jwtService.getIssuer(),
              jwtService.getExpireAt()
      );

    }
}
