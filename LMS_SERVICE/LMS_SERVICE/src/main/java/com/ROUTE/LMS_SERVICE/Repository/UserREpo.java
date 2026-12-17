package com.ROUTE.LMS_SERVICE.Repository;

import com.ROUTE.LMS_SERVICE.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserREpo  extends JpaRepository<User,Long> {
    Optional<User> findByEmail(String email);
    Boolean existsByEmailIgnoreCase(String email);
}
