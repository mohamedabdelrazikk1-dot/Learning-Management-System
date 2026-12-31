package com.ROUTE.LMS_SERVICE.Controller;

import com.ROUTE.LMS_SERVICE.DTOs.CreateInstructorRequest;
import com.ROUTE.LMS_SERVICE.DTOs.CreateInstructorResponse;
import com.ROUTE.LMS_SERVICE.DTOs.UserProfileResponseDTO;
import com.ROUTE.LMS_SERVICE.Service.ProfileService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
public class MeController {

    private final ProfileService profileService;
    @GetMapping("/api/v1/users/me")
    public UserProfileResponseDTO getMyProfile(  @AuthenticationPrincipal UserDetails userDetails){
        return profileService.getMyProfile(userDetails);
    }

      @PreAuthorize("hasRole('ADMIN')")
      @PostMapping("/api/v1/admin/users")
    public CreateInstructorResponse createInstructor(@RequestBody @Valid CreateInstructorRequest createInstructorRequest){

    return  profileService.createInstructor(createInstructorRequest);

    }


}
