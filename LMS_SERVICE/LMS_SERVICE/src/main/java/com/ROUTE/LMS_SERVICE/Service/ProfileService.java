package com.ROUTE.LMS_SERVICE.Service;

import com.ROUTE.LMS_SERVICE.DTOs.CreateInstructorRequest;
import com.ROUTE.LMS_SERVICE.DTOs.CreateInstructorResponse;
import com.ROUTE.LMS_SERVICE.DTOs.UserProfileResponseDTO;
import com.ROUTE.LMS_SERVICE.Entity.User;
import com.ROUTE.LMS_SERVICE.Exceptions.ApiException;
import com.ROUTE.LMS_SERVICE.Repository.UserREpo;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class ProfileService {
    private final UserREpo userREpo;
    private final PasswordEncoder passwordEncoder;
    @Transactional
    public UserProfileResponseDTO getMyProfile(UserDetails userDetails) {
        User user = userREpo.findByEmail(userDetails.getUsername()).orElseThrow(
                ()-> new ApiException(
                        "User not Found",
                        HttpStatus.NOT_FOUND,
                        "User not found"
                )
        );

        return new UserProfileResponseDTO(
                user.getId(),
                user.getFullName(),
                user.getEmail(),
                user.getRole()
        );
    }
    public CreateInstructorResponse createInstructor(CreateInstructorRequest request){
        User instructor = new User();
        instructor.setCreatedAt(request.createdAt());
        instructor.setEmail(request.email());
        instructor.setPassword(passwordEncoder.encode(request.password()));
        instructor.setRole(request.role());
        instructor.setPhone(request.phone());
        instructor.setFullName(request.name());

        User savedInstructor = userREpo.save(instructor);

        return new CreateInstructorResponse(
                savedInstructor.getId(),
                savedInstructor.getFullName(),
                savedInstructor.getEmail(),
                savedInstructor.getPhone(),
                savedInstructor.getCreatedAt()
        );


    }
}
