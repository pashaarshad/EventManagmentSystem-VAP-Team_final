package com.EMS_RAD_Main.repository; 

import  com.EMS_RAD_Main.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    // Example custom finder:
    // Optional<User> findByEmail(String email);
}
